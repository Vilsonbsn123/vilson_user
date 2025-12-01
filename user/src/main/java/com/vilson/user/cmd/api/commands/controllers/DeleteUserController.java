package com.vilson.user.cmd.api.commands.controllers;

import com.vilson.cqrs.core.api.commands.dispatchers.CommandDispatcherIntf;
import com.vilson.cqrs.core.api.response.BaseResponse;
import com.vilson.cqrs.core.exceptions.AggregateNotFoundException;
import com.vilson.user.cmd.api.commands.DeleteUserCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping(path = "/api/v1/deleteUser")
public class DeleteUserController {
    private final Logger logger = Logger.getLogger(this.getClass().getName());

    @Autowired
    private CommandDispatcherIntf commandDispatcherIntf;

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<BaseResponse> deleteUser(@PathVariable(value = "id") String id) {
        try {
            commandDispatcherIntf.send(new DeleteUserCommand(id));
            return new ResponseEntity<>(new BaseResponse("User delete request successfully completed!"), HttpStatus.OK);
        } catch (IllegalStateException | AggregateNotFoundException e) {
            logger.log(Level.WARNING, MessageFormat.format("Client made a bad request - {0}.", e.toString()));
            return new ResponseEntity<>(new BaseResponse(e.toString()), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            var safeErrorMessage = MessageFormat.format("Error while processing request to delete user with id - {0}.", id);
            logger.log(Level.SEVERE, safeErrorMessage, e);
            return new ResponseEntity<>(new BaseResponse(safeErrorMessage), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
