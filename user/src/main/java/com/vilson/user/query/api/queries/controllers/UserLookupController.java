package com.vilson.user.query.api.queries.controllers;

import com.vilson.cqrs.query.api.queries.dispatchers.QueryDispatcherIntf;
import com.vilson.user.query.api.queries.FindAllUsersQuery;
import com.vilson.user.query.api.response.UserLookupResponse;
import com.vilson.user.query.db.domain.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.MessageFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping(path = "/api/v1/users")
public class UserLookupController {
    private final Logger logger = Logger.getLogger(this.getClass().getName());

    @Autowired
    private QueryDispatcherIntf queryDispatcherIntf;

    @GetMapping(path = "/")
    public ResponseEntity<UserLookupResponse> getAllAccounts() {
        try {
            List<UserEntity> userList = queryDispatcherIntf.send(new FindAllUsersQuery());
            if (userList == null || userList.size() == 0) {
                return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
            }
            var response = UserLookupResponse.builder()
                    .users(userList)
                    .message(MessageFormat.format("Successfully returned {0} user(s)!", userList.size()))
                    .build();
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            var safeErrorMessage = "Failed to complete get all users request!";
            logger.log(Level.SEVERE, safeErrorMessage, e);
            return new ResponseEntity<>(new UserLookupResponse(safeErrorMessage), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }}
