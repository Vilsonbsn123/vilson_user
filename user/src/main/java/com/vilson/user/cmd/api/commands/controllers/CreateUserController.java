package com.vilson.user.cmd.api.commands.controllers;

import com.vilson.cqrs.core.api.commands.dispatchers.CommandDispatcherIntf;
import com.vilson.cqrs.core.api.response.BaseResponse;
import com.vilson.user.cmd.api.commands.CreateUserCommand;
import com.vilson.user.cmd.api.response.BaseIdResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.MessageFormat;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping(path = "/api/v1/createUser")
public class CreateUserController {
    private final Logger logger = Logger.getLogger(this.getClass().getName());

    @Autowired
    private CommandDispatcherIntf commandDispatcherIntf;

    @PostMapping
    public ResponseEntity<BaseResponse> createUser(@RequestBody CreateUserCommand command) {
        var id = UUID.randomUUID().toString();
        command.setId(id);
        try {
            commandDispatcherIntf.send(command);
            return new ResponseEntity<>(new BaseIdResponse("User creation request completed successfully!", id), HttpStatus.CREATED);
        } catch (IllegalStateException e) {
            logger.log(Level.WARNING, MessageFormat.format("Client made a bad request - {0}.", e.toString()));
            return new ResponseEntity<>(new BaseResponse(e.toString()), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            var safeErrorMessage = MessageFormat.format("Error while processing request to open a new bank account for id - {0}.", id);
            logger.log(Level.SEVERE, safeErrorMessage, e);
            return new ResponseEntity<>(new BaseIdResponse(safeErrorMessage, id), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }}
