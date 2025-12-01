package com.vilson.user.common.api.events;

import com.vilson.cqrs.core.api.events.BaseEvent;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
public class DeleteUserEvent extends BaseEvent {
}
