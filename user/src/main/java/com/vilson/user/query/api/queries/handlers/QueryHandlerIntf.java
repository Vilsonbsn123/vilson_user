package com.vilson.user.query.api.queries.handlers;

import com.vilson.cqrs.query.db.domain.BaseEntity;
import com.vilson.user.query.api.queries.FindAllUsersQuery;
import com.vilson.user.query.api.queries.FindExternalProjectByUserQuery;

import java.util.List;

public interface QueryHandlerIntf {
    List<BaseEntity> handle(FindAllUsersQuery query);
    List<BaseEntity> handle(FindExternalProjectByUserQuery query);
}
