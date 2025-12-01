package com.vilson.cqrs.query.api.queries.dispatchers;

import com.vilson.cqrs.query.db.domain.BaseEntity;
import com.vilson.cqrs.core.api.queries.BaseQuery;
import com.vilson.cqrs.query.api.queries.handlers.QueryHandlerMethodIntf;

import java.text.MessageFormat;
import java.util.*;
import java.util.logging.*;

public abstract class BaseQueryDispatcherImpl implements QueryDispatcherIntf {
    private final Logger logger = Logger.getLogger(this.getClass().getName());
    private final Map<Class<? extends BaseQuery>, List<QueryHandlerMethodIntf>> routes = new HashMap<>();

    @Override
    public <T extends BaseQuery> void registerHandler(Class<T> type, QueryHandlerMethodIntf<T> handler) {
        var handlers = routes.computeIfAbsent(type, c -> new LinkedList<>());
        handlers.add(handler);
        logger.log(Level.INFO, MessageFormat.format("The handler {0} was registered for {1}", handler.getClass().getSimpleName(), type.getSimpleName()));
    }

    @Override
    public <U extends BaseEntity> List<U> send(BaseQuery query) {
        var handlers = routes.get(query.getClass());
        if (handlers == null || handlers.size() <= 0) {
            logger.log(Level.SEVERE, MessageFormat.format("No handler was registered for {0}!", query.getClass().getSimpleName()));
            throw new RuntimeException(MessageFormat.format("No handler was registered for {0}!", query.getClass().getSimpleName()));
        }
        if (handlers.size() > 1) {
            logger.log(Level.SEVERE, MessageFormat.format("Cannot send {0} to more than one handler!", query.getClass().getSimpleName()));
            throw new RuntimeException(MessageFormat.format("Cannot send {0} to more than one handler!", query.getClass().getSimpleName()));
        }
        var handler = handlers.get(0);
        logger.log(Level.INFO, MessageFormat.format("Calling {0} to handle {1}!", handler.getClass().getSimpleName(), query.getClass().getSimpleName()));
        return handler.handle(query);
    }
}
