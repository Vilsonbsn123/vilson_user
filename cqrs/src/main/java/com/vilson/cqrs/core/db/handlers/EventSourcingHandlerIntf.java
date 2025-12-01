package com.vilson.cqrs.core.db.handlers;

import com.vilson.cqrs.core.db.domain.AggregateRoot;

public interface EventSourcingHandlerIntf<T extends AggregateRoot> {
    void save(AggregateRoot aggregate);
    T getById(String id);
    void republishEvents();
    T newAggregate();
    boolean canUseAggregate(T aggregate);
}
