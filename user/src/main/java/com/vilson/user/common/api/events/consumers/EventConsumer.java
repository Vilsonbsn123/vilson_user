package com.vilson.user.common.api.events.consumers;

import com.vilson.cqrs.core.api.events.dispatchers.EventDispatcherIntf;
import com.vilson.user.common.api.events.AddExternalProjectToUserEvent;
import com.vilson.user.common.api.events.CreateUserEvent;
import com.vilson.user.common.api.events.DeleteUserEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
public class EventConsumer implements EventConsumerIntf {
    @Autowired
    private EventDispatcherIntf eventDispatcherIntf;

    @KafkaListener(topics = "CreateUserEvent", groupId = "${spring.kafka.consumer.group-id}")
    @Override
    public void consume(CreateUserEvent event, Acknowledgment ack) {
        eventDispatcherIntf.on(event);
        ack.acknowledge();
    }

    @KafkaListener(topics = "DeleteUserEvent", groupId = "${spring.kafka.consumer.group-id}")
    @Override
    public void consume(DeleteUserEvent event, Acknowledgment ack) {
        eventDispatcherIntf.on(event);
        ack.acknowledge();
    }

    @KafkaListener(topics = "AddExternalProjectToUserEvent", groupId = "${spring.kafka.consumer.group-id}")
    @Override
    public void consume(AddExternalProjectToUserEvent event, Acknowledgment ack) {
        eventDispatcherIntf.on(event);
        ack.acknowledge();
    }
}
