package com.vilson.cqrs.core.api.events.dispatchers;

import com.vilson.cqrs.core.api.events.BaseEvent;
import com.vilson.cqrs.core.api.events.handlers.EventHandlerMethodIntf;

import java.text.MessageFormat;
import java.util.*;
import java.util.logging.*;

public abstract class BaseEventDispatcherImpl implements EventDispatcherIntf {
    private final Logger logger = Logger.getLogger(this.getClass().getName());

    private final Map<Class<? extends BaseEvent>, List<EventHandlerMethodIntf>> routes = new HashMap<>();
    @Override
    public <T extends BaseEvent> void registerHandler(Class<T> type, EventHandlerMethodIntf<T> handler) {
        var handlers = routes.computeIfAbsent(type, c -> new LinkedList<>());
        handlers.add(handler);
        logger.log(Level.INFO, MessageFormat.format("The handler {0} was registered for {1}", handler.getClass().getSimpleName(), type.getSimpleName()));
    }

    @Override
    public void on(BaseEvent event) {
        var handlers = routes.get(event.getClass());
        if (handlers != null) {
            for (var handler:handlers) {
                logger.log(Level.INFO, MessageFormat.format("Calling {0} to handle {1}!", handler.getClass().getSimpleName(), event.getClass().getSimpleName()));
                handler.on(event);
            }
        } else {
            logger.log(Level.WARNING, MessageFormat.format("No handler was registered for {0}!", event.getClass().getSimpleName()));
        }
    }
}
