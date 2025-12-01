package com.vilson.user.common.api.events.consumers;

import com.vilson.user.common.api.events.AddExternalProjectToUserEvent;
import com.vilson.user.common.api.events.CreateUserEvent;
import com.vilson.user.common.api.events.DeleteUserEvent;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;

public interface EventConsumerIntf {
    void consume(@Payload CreateUserEvent event, Acknowledgment ack);
    void consume(@Payload DeleteUserEvent event, Acknowledgment ack);
    void consume(@Payload AddExternalProjectToUserEvent event, Acknowledgment ack);
}
