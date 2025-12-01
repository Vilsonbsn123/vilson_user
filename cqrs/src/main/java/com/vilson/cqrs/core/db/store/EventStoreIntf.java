package com.vilson.cqrs.core.db.store;

import com.vilson.cqrs.core.db.domain.AggregateRoot;
import com.vilson.cqrs.core.api.events.BaseEvent;

import java.util.List;

public interface EventStoreIntf<T extends AggregateRoot> {
    void saveEvents(String aggregateId, Iterable<BaseEvent> events, int expectedVersion);
    List<BaseEvent> getEvents(String aggregateId);
    List<String> getAggregateIds();
    Class<T> getAggregateClass();
}
