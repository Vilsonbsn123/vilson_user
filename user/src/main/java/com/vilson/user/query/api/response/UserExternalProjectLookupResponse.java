package com.vilson.user.query.api.response;

import com.vilson.cqrs.core.api.response.BaseResponse;
import com.vilson.user.query.db.domain.UserExternalProject;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class UserExternalProjectLookupResponse extends BaseResponse {
    private List<UserExternalProject> userExternalProjects;

    public UserExternalProjectLookupResponse(String message) {
        super(message);
    }
}
