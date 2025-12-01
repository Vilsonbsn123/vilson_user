package com.vilson.user.query.api.queries;

import com.vilson.cqrs.core.api.queries.BaseQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
public class FindExternalProjectByUserQuery extends BaseQuery {
    private String user_id;
}
