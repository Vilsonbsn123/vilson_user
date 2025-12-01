package com.vilson.user.common.api.events;

import com.vilson.cqrs.core.api.events.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CreateUserEvent extends BaseEvent {
    private String name;
    private String email;
    private String password;
}
