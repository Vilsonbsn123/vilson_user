package com.vilson.cqrs.core.api.commands.dispatchers;

import com.vilson.cqrs.core.api.commands.BaseCommand;
import com.vilson.cqrs.core.api.commands.handlers.CommandHandlerMethodIntf;

public interface CommandDispatcherIntf {
    <T extends BaseCommand> void registerHandler(Class<T> type, CommandHandlerMethodIntf<T> handler);
    void send(BaseCommand command);
}
