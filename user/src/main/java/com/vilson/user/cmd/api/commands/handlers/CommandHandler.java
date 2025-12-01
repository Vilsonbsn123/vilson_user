package com.vilson.user.cmd.api.commands.handlers;

import com.vilson.user.cmd.api.commands.AddExternalProjectToUserCommand;
import com.vilson.user.cmd.api.commands.CreateUserCommand;
import com.vilson.user.cmd.api.commands.DeleteUserCommand;
import com.vilson.user.cmd.api.commands.RestoreReadDbCommand;
import com.vilson.cqrs.core.db.handlers.EventSourcingHandlerIntf;
import com.vilson.user.cmd.db.domain.UserAggregate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// The 'ConcreteColleague' class
@Service
public class CommandHandler implements CommandHandlerIntf {
    @Autowired
    private EventSourcingHandlerIntf<UserAggregate> eventSourcingHandlerIntf;

    @Override
    public void handle(RestoreReadDbCommand command) {
        eventSourcingHandlerIntf.republishEvents();
    }

    @Override
    public void handle(AddExternalProjectToUserCommand command) {
        var aggregate = eventSourcingHandlerIntf.getById(command.getUser_id());
        aggregate.addExternalProjectToUser(command);
        eventSourcingHandlerIntf.save(aggregate);
    }

    @Override
    public void handle(CreateUserCommand command) {
        var aggregate = new UserAggregate(command);
        eventSourcingHandlerIntf.save(aggregate);
    }

    @Override
    public void handle(DeleteUserCommand command) {
        var aggregate = eventSourcingHandlerIntf.getById(command.getId());
        aggregate.deleteUser();
        eventSourcingHandlerIntf.save(aggregate);
    }
}
