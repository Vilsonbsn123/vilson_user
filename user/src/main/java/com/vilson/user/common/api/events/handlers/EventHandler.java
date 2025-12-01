package com.vilson.user.common.api.events.handlers;

import com.vilson.user.common.api.events.AddExternalProjectToUserEvent;
import com.vilson.user.common.api.events.CreateUserEvent;
import com.vilson.user.common.api.events.DeleteUserEvent;
import com.vilson.user.query.db.domain.UserEntity;
import com.vilson.user.query.db.domain.UserExternalProject;
import com.vilson.user.query.db.repository.UserEntityRepositoryIntf;
import com.vilson.user.query.db.repository.UserExternalProjectRepositoryIntf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class EventHandler implements EventHandlerIntf {
    private final Logger logger = Logger.getLogger(this.getClass().getName());
    @Autowired
    private UserEntityRepositoryIntf userEntityRepositoryIntf;
    @Autowired
    private UserExternalProjectRepositoryIntf userExternalProjectRepositoryIntf;

    @Override
    public void on(CreateUserEvent event) {
        logger.log(Level.INFO, MessageFormat.format("{0} was called with ID {1}", event.getClass().getSimpleName(), event.getId()));
        var userEntity = UserEntity.builder()
                .id(event.getId())
                .name(event.getName())
                .email(event.getEmail())
                .password(event.getPassword())
                .build();
        userEntityRepositoryIntf.save(userEntity);
        logger.log(Level.INFO, MessageFormat.format("{0} executed with ID {1}", event.getClass().getSimpleName(), event.getId()));
    }

    @Override
    public void on(DeleteUserEvent event) {
        logger.log(Level.INFO, MessageFormat.format("{0} was called with ID {1}", event.getClass().getSimpleName(), event.getId()));
        userEntityRepositoryIntf.deleteById(event.getId());
        logger.log(Level.INFO, MessageFormat.format("{0} executed with ID {1}", event.getClass().getSimpleName(), event.getId()));
    }

    @Override
    public void on(AddExternalProjectToUserEvent event) {
        logger.log(Level.INFO, MessageFormat.format("{0} was called with ID {1}", event.getClass().getSimpleName(), event.getId()));
        var userExternalProject = UserExternalProject.builder()
                .id(event.getId())
                .name(event.getName())
                .user_id(event.getUser_id())
                .build();
        userExternalProjectRepositoryIntf.save(userExternalProject);
        logger.log(Level.INFO, MessageFormat.format("{0} executed with ID {1}", event.getClass().getSimpleName(), event.getId()));
    }
}
