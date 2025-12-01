package com.vilson.user;

import com.vilson.user.cmd.api.commands.AddExternalProjectToUserCommand;
import com.vilson.user.cmd.api.commands.CreateUserCommand;
import com.vilson.user.cmd.api.commands.DeleteUserCommand;
import com.vilson.user.cmd.api.commands.RestoreReadDbCommand;
import com.vilson.user.cmd.api.commands.handlers.CommandHandlerIntf;
import com.vilson.user.common.api.events.AddExternalProjectToUserEvent;
import com.vilson.user.common.api.events.CreateUserEvent;
import com.vilson.user.common.api.events.DeleteUserEvent;
import com.vilson.user.query.api.queries.FindAllUsersQuery;
import com.vilson.user.query.api.queries.FindExternalProjectByUserQuery;
import com.vilson.user.query.api.queries.handlers.QueryHandlerIntf;
import com.vilson.user.common.api.events.handlers.EventHandlerIntf;
import com.vilson.cqrs.core.api.commands.dispatchers.CommandDispatcherIntf;
import com.vilson.cqrs.core.api.events.dispatchers.EventDispatcherIntf;
import com.vilson.cqrs.query.api.queries.dispatchers.QueryDispatcherIntf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.annotation.PostConstruct;

@SpringBootApplication
public class VilsonUserApplication {

	@Autowired
	private CommandDispatcherIntf commandDispatcherIntf;

	@Autowired
	private CommandHandlerIntf commandHandlerIntf;

	@Autowired
	private QueryDispatcherIntf queryDispatcherIntf;

	@Autowired
	private QueryHandlerIntf queryHandlerIntf;

	@Autowired
	private EventHandlerIntf eventHandlerIntf;

	@Autowired
	private EventDispatcherIntf eventDispatcherIntf;


	public static void main(String[] args) {
		SpringApplication.run(VilsonUserApplication.class, args);
	}

	@PostConstruct
	public void registerHandlers() {
        commandDispatcherIntf.registerHandler(CreateUserCommand.class, commandHandlerIntf::handle);
        commandDispatcherIntf.registerHandler(DeleteUserCommand.class, commandHandlerIntf::handle);
        commandDispatcherIntf.registerHandler(AddExternalProjectToUserCommand.class, commandHandlerIntf::handle);
        commandDispatcherIntf.registerHandler(RestoreReadDbCommand.class, commandHandlerIntf::handle);
        queryDispatcherIntf.registerHandler(FindAllUsersQuery.class, queryHandlerIntf::handle);
        queryDispatcherIntf.registerHandler(FindExternalProjectByUserQuery.class, queryHandlerIntf::handle);
        eventDispatcherIntf.registerHandler(CreateUserEvent.class, eventHandlerIntf::on);
        eventDispatcherIntf.registerHandler(DeleteUserEvent.class, eventHandlerIntf::on);
        eventDispatcherIntf.registerHandler(AddExternalProjectToUserEvent.class, eventHandlerIntf::on);
	}

}
