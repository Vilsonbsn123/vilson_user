package com.vilson.user.common.api.events.handlers;

import com.vilson.user.common.api.events.AddExternalProjectToUserEvent;
import com.vilson.user.common.api.events.CreateUserEvent;
import com.vilson.user.common.api.events.DeleteUserEvent;

public interface EventHandlerIntf {
    void on(CreateUserEvent event);
    void on(DeleteUserEvent event);
    void on(AddExternalProjectToUserEvent event);
}
