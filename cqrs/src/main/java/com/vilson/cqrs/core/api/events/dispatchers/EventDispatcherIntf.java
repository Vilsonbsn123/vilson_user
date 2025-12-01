package com.vilson.cqrs.core.api.events.dispatchers;

import com.vilson.cqrs.core.api.events.BaseEvent;
import com.vilson.cqrs.core.api.events.handlers.EventHandlerMethodIntf;

public interface EventDispatcherIntf {
    <T extends BaseEvent> void registerHandler(Class<T> type, EventHandlerMethodIntf<T> handler);
    void on(BaseEvent command);
}
