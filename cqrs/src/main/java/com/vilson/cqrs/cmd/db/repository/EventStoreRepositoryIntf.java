package com.vilson.cqrs.cmd.db.repository;

import com.vilson.cqrs.cmd.db.domain.EventModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EventStoreRepositoryIntf<T extends EventModel, ID> extends MongoRepository<T, ID> {
    List<T> findByAggregateIdentifier(ID aggregateIdentifier);
}
