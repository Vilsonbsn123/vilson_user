package com.vilson.cqrs.cmd.db.store;

import com.vilson.cqrs.cmd.db.repository.EventStoreRepositoryIntf;
import com.vilson.cqrs.core.db.domain.AggregateRoot;
import com.vilson.cqrs.core.api.events.BaseEvent;
import com.vilson.cqrs.cmd.db.domain.EventModel;
import com.vilson.cqrs.core.exceptions.AggregateNotFoundException;
import com.vilson.cqrs.core.exceptions.ConcurrencyException;
import com.vilson.cqrs.core.api.events.producers.EventProducerIntf;
import com.vilson.cqrs.core.db.store.EventStoreIntf;
import org.springframework.beans.factory.annotation.Autowired;

import java.text.MessageFormat;
import java.util.*;
import java.util.logging.*;
import java.util.stream.Collectors;

public abstract class BaseEventStoreImpl<T extends AggregateRoot> implements EventStoreIntf<T>{
    private final Logger logger = Logger.getLogger(this.getClass().getName());
    @Autowired
    private EventProducerIntf eventProducerIntf;

    @Autowired
    private EventStoreRepositoryIntf eventStoreRepositoryIntf;

    @Override
    public void saveEvents(String aggregateId, Iterable<BaseEvent> events, int expectedVersion) {
        List<EventModel>  eventStream = eventStoreRepositoryIntf.findByAggregateIdentifier(aggregateId);
        if (expectedVersion != -1 && eventStream.get(eventStream.size() - 1).getVersion() != expectedVersion) {
            logger.log(Level.SEVERE, MessageFormat.format("The aggregateId {0} has a concurrency problem with expected version {1}", aggregateId, expectedVersion));
            throw new ConcurrencyException();
        }
        var version = expectedVersion;
        for (var event: events) {
            version++;
            event.setVersion(version);
            var eventModel = EventModel.builder()
                    .timeStamp(new Date())
                    .aggregateIdentifier(aggregateId)
                    .aggregateType(getAggregateClass().getTypeName())
                    .version(version)
                    .eventType(event.getClass().getTypeName())
                    .eventData(event)
                    .build();
            logger.log(Level.INFO, MessageFormat.format("Saving {0} for {1} {2}", event.getClass().getSimpleName(), getAggregateClass().getSimpleName(), aggregateId));
            EventModel persistedEvent = (EventModel) eventStoreRepositoryIntf.save(eventModel);
            if (!persistedEvent.getId().isEmpty()) {
                eventProducerIntf.produce(event.getClass().getSimpleName(), event);
            }
        }
    }

    @Override
    public List<BaseEvent> getEvents(String aggregateId) {
        logger.log(Level.INFO, MessageFormat.format("Retrieving all the events for {0} Id {1}!", getAggregateClass().getSimpleName(), aggregateId));
        List<EventModel> eventStream = eventStoreRepositoryIntf.findByAggregateIdentifier(aggregateId);
        if (eventStream == null || eventStream.isEmpty()) {
            logger.log(Level.SEVERE, MessageFormat.format("Incorrect {0} ID provided - {1}!", getAggregateClass().getSimpleName(), aggregateId));
            throw new AggregateNotFoundException(MessageFormat.format("Incorrect {0} ID provided - {1}!", getAggregateClass().getSimpleName(), aggregateId));
        }
        return eventStream.stream().map(x -> x.getEventData()).collect(Collectors.toList());
    }

    @Override
    public List<String> getAggregateIds() {
        logger.log(Level.INFO, MessageFormat.format("Retrieving all the {0} Ids!", getAggregateClass().getSimpleName()));
        List<EventModel> eventStream = eventStoreRepositoryIntf.findAll();
        if (eventStream == null || eventStream.isEmpty()) {
            logger.log(Level.SEVERE, MessageFormat.format("Could not retrieve event stream from the {0} event store!", getAggregateClass().getSimpleName()));
            throw new IllegalStateException(MessageFormat.format("Could not retrieve event stream from the {0} event store!", getAggregateClass().getSimpleName()));
        }
        return eventStream.stream().map(EventModel::getAggregateIdentifier).distinct().collect(Collectors.toList());
    }
}
