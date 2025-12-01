package com.vilson.cqrs.core.api.events.consumers;

import com.vilson.cqrs.core.api.events.BaseEvent;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;

@FunctionalInterface
public interface EventConsumerMethodIntf<T extends BaseEvent> {
    void consume(@Payload T event, Acknowledgment ack);
}
