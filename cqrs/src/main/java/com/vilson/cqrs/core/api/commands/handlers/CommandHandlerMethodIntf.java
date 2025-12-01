package com.vilson.cqrs.core.api.commands.handlers;

import com.vilson.cqrs.core.api.commands.BaseCommand;

@FunctionalInterface
public interface CommandHandlerMethodIntf<T extends BaseCommand> {
    void handle(T command);
}
