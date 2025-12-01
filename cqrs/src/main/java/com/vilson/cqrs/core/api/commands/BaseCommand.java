package com.vilson.cqrs.core.api.commands;

import com.vilson.cqrs.core.api.messages.Message;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public abstract class BaseCommand extends Message {
    public BaseCommand(String id) {
        super(id);
    }
}
