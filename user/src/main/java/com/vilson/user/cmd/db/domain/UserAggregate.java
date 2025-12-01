package com.vilson.user.cmd.db.domain;

import com.vilson.cqrs.core.db.domain.AggregateRoot;
import com.vilson.user.cmd.api.commands.AddExternalProjectToUserCommand;
import com.vilson.user.cmd.api.commands.CreateUserCommand;
import com.vilson.user.common.api.events.AddExternalProjectToUserEvent;
import com.vilson.user.common.api.events.CreateUserEvent;
import com.vilson.user.common.api.events.DeleteUserEvent;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public class UserAggregate extends AggregateRoot {
    @Getter
    private Boolean active;
    @Getter
    private String name;
    @Getter
    private String email;
    @Getter
    private String password;
    @Getter
    private List<String> projects = new ArrayList<>();
    public UserAggregate(CreateUserCommand command){
        raiseEvent(CreateUserEvent.builder()
                .id(command.getId())
                .name(command.getName())
                .email(command.getEmail())
                .password(command.getPassword())
                .build());
    }

    public void apply(CreateUserEvent event) {
        this.active = true;
        this.id = event.getId();
        this.name = event.getName();
        this.email = event.getEmail();
        this.password = event.getPassword();
    }

    public void deleteUser() {
        if (!this.active) {
            throw new IllegalStateException("The user has already been deleted!");
        }
        raiseEvent(DeleteUserEvent.builder()
                .id(this.id)
                .build());
    }

    public void apply(DeleteUserEvent event) {
        this.id = event.getId();
        this.active = false;
    }

    public void addExternalProjectToUser(AddExternalProjectToUserCommand command) {
        if (!this.active) {
            throw new IllegalStateException("The user has already been deleted!");
        }
        raiseEvent(AddExternalProjectToUserEvent.builder()
                .id(command.getId())
                .user_id(command.getUser_id())
                .name(command.getName())
                .build());
    }

    public void apply(AddExternalProjectToUserEvent event) {
        this.projects.add(event.getName());
    }
}
