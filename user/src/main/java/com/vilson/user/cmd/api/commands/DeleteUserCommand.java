package com.vilson.user.cmd.api.commands;

import com.vilson.cqrs.core.api.commands.BaseCommand;

public class DeleteUserCommand extends BaseCommand {
    public DeleteUserCommand(String id) {
        super(id);
    }
}
