package com.vilson.user.cmd.api.response;

import com.vilson.cqrs.core.api.response.BaseResponse;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class BaseIdResponse extends BaseResponse {
    private String id;

    public BaseIdResponse(String message, String id) {
        super(message);
        this.id = id;
    }
}
