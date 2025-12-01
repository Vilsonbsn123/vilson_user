package com.vilson.cqrs.query.api.queries.handlers;

import com.vilson.cqrs.core.api.queries.BaseQuery;
import com.vilson.cqrs.query.db.domain.BaseEntity;

import java.util.List;

@FunctionalInterface
public interface QueryHandlerMethodIntf<T extends BaseQuery> {
    List<BaseEntity> handle(T query);
}
