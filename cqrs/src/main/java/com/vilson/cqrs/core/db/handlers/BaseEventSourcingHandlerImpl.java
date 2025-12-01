package com.vilson.cqrs.core.db.handlers;

import com.vilson.cqrs.core.db.domain.AggregateRoot;
import com.vilson.cqrs.core.api.events.BaseEvent;
import com.vilson.cqrs.core.db.store.EventStoreIntf;
import com.vilson.cqrs.core.api.events.producers.EventProducerIntf;
import org.springframework.beans.factory.annotation.Autowired;

import java.text.MessageFormat;
import java.util.*;
import java.util.logging.*;

public abstract class BaseEventSourcingHandlerImpl<T extends AggregateRoot> implements EventSourcingHandlerIntf<T>{
    private final Logger logger = Logger.getLogger(this.getClass().getName());
    @Autowired
    private EventStoreIntf eventStoreIntf;

    @Autowired
    private EventProducerIntf eventProducerIntf;

    @Override
    public void save(AggregateRoot aggregate) {
        logger.log(Level.INFO, MessageFormat.format("Saving {0} ID {1} for version {2}", aggregate.getClass().getSimpleName(), aggregate.getId(), aggregate.getVersion()));
        eventStoreIntf.saveEvents(aggregate.getId(), aggregate.getUncommittedChanges(), aggregate.getVersion());
        aggregate.markChangesAsCommitted();
    }

    @Override
    public T getById(String id) {
        var aggregate = newAggregate();
        List<BaseEvent> events = eventStoreIntf.getEvents(id);
        if (events != null && !events.isEmpty()) {
            aggregate.replayEvents(events);
            var latestVersion = events.stream().map(x -> x.getVersion()).max(Comparator.naturalOrder());
            aggregate.setVersion(latestVersion.get());
        }
        return aggregate;
    }

    @Override
    public void republishEvents() {
        List<String> aggregateIds = eventStoreIntf.getAggregateIds();
        for(var aggregateId: aggregateIds) {
            var aggregate = getById(aggregateId);
            logger.log(Level.INFO, MessageFormat.format("Republishing events for {0} ID {1}!", aggregate.getClass().getSimpleName(), aggregate.getId()));
            if (aggregate == null || !canUseAggregate(aggregate)) continue;
            List<BaseEvent> events = eventStoreIntf.getEvents(aggregateId);
            for(var event: events) {
                eventProducerIntf.produce(event.getClass().getSimpleName(), event);
            }
        }
    }
}
