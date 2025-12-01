package com.vilson.cqrs.query.db.repository;

import com.vilson.cqrs.query.db.domain.BaseEntity;
import org.springframework.data.repository.CrudRepository;

public interface BaseEntityRepositoryIntf<T extends BaseEntity, ID> extends CrudRepository<T, ID> {

}
