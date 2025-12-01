package com.vilson.cqrs.core.api.events.producers;

import com.vilson.cqrs.core.api.events.BaseEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;

import java.text.MessageFormat;
import java.util.logging.*;

public class BaseEventProducerImpl implements EventProducerIntf {
    private final Logger logger = Logger.getLogger(this.getClass().getName());
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    public void produce(String topic, BaseEvent event) {
        logger.log(Level.INFO, MessageFormat.format("Producing {0} to topic {1}", event.getClass().getSimpleName(), topic));
        this.kafkaTemplate.send(topic, event);
    }
}
