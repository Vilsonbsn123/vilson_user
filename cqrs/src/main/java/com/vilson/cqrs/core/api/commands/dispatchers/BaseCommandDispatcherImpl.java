package com.vilson.cqrs.core.api.commands.dispatchers;

import com.vilson.cqrs.core.api.commands.BaseCommand;
import com.vilson.cqrs.core.api.commands.handlers.CommandHandlerMethodIntf;

import java.text.MessageFormat;
import java.util.*;
import java.util.logging.*;

public abstract class BaseCommandDispatcherImpl implements CommandDispatcherIntf {
    private final Logger logger = Logger.getLogger(this.getClass().getName());
    private final Map<Class<? extends BaseCommand>, List<CommandHandlerMethodIntf>> routes = new HashMap<>();

    @Override
    public <T extends BaseCommand> void registerHandler(Class<T> type, CommandHandlerMethodIntf<T> handler) {
        var handlers = routes.computeIfAbsent(type, c -> new LinkedList<>());
        handlers.add(handler);
        logger.log(Level.INFO, MessageFormat.format("The handler {0} was registered for {1}", handler, type));
    }

    @Override
    public void send(BaseCommand command) {
        var handlers = routes.get(command.getClass());
        if (handlers == null || handlers.size() == 0) {
            logger.log(Level.SEVERE, MessageFormat.format("No handler was registered for {0}!", command.getClass().getSimpleName()));
            throw new RuntimeException(MessageFormat.format("No handler was registered for {0}!", command.getClass().getSimpleName()));
        }
        if (handlers.size() > 1) {
            logger.log(Level.SEVERE, MessageFormat.format("Cannot send {0} to more than one handler!", command.getClass().getSimpleName()));
            throw new RuntimeException(MessageFormat.format("Cannot send {0} to more than one handler!", command.getClass().getSimpleName()));
        }
        var handler = handlers.get(0);
        logger.log(Level.INFO, MessageFormat.format("Calling {0} to handle {1}!", handler.getClass().getSimpleName(), command.getClass().getSimpleName()));
        handler.handle(command);
    }
}
