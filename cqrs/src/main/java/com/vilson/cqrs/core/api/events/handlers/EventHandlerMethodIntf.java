package com.vilson.cqrs.core.api.events.handlers;

import com.vilson.cqrs.core.api.events.BaseEvent;

@FunctionalInterface
public interface EventHandlerMethodIntf<T extends BaseEvent> {
    void on(T event);
}
