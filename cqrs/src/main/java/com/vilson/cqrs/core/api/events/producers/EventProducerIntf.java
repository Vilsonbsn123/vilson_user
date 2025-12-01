package com.vilson.cqrs.core.api.events.producers;

import com.vilson.cqrs.core.api.events.BaseEvent;

public interface EventProducerIntf {
    void produce(String topic, BaseEvent event);
}
