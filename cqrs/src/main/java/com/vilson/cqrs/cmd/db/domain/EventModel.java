package com.vilson.cqrs.cmd.db.domain;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.vilson.cqrs.core.api.events.BaseEvent;

import java.util.Date;

@Data
@SuperBuilder
@Document(collection = "eventStore")
@NoArgsConstructor
public class EventModel {
    @Id
    private String id;
    private Date timeStamp;
    private String aggregateIdentifier;
    private String aggregateType;
    private int version;
    private String eventType;
    private BaseEvent eventData;
}
