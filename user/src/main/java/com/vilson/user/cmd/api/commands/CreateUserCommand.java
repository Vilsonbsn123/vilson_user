package com.vilson.user.cmd.api.commands;

import com.vilson.cqrs.core.api.commands.BaseCommand;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreateUserCommand extends BaseCommand {
    private String name;
    private String email;
    private String password;
}
