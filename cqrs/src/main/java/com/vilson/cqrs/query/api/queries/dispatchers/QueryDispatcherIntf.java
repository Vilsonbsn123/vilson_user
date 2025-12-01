package com.vilson.cqrs.query.api.queries.dispatchers;

import com.vilson.cqrs.query.db.domain.BaseEntity;
import com.vilson.cqrs.core.api.queries.BaseQuery;
import com.vilson.cqrs.query.api.queries.handlers.QueryHandlerMethodIntf;

import java.util.List;

public interface QueryDispatcherIntf {
    <T extends BaseQuery> void registerHandler(Class<T> type, QueryHandlerMethodIntf<T> handler);
    <U extends BaseEntity> List<U> send(BaseQuery query);
}
