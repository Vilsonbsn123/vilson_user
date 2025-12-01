package com.vilson.user.cmd.api.commands;

import com.vilson.cqrs.core.api.commands.BaseCommand;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class AddExternalProjectToUserCommand extends BaseCommand {
    private String user_id;
    private String name;
}
