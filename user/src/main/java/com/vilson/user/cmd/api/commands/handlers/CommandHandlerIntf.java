package com.vilson.user.cmd.api.commands.handlers;

import com.vilson.user.cmd.api.commands.AddExternalProjectToUserCommand;
import com.vilson.user.cmd.api.commands.CreateUserCommand;
import com.vilson.user.cmd.api.commands.DeleteUserCommand;
import com.vilson.user.cmd.api.commands.RestoreReadDbCommand;

public interface CommandHandlerIntf {
    void handle(RestoreReadDbCommand command);

    void handle(AddExternalProjectToUserCommand command);

    void handle(CreateUserCommand command);

    void handle(DeleteUserCommand command);
}
