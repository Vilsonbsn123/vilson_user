package com.vilson.user.cmd.db.handlers;

import com.vilson.cqrs.core.db.handlers.BaseEventSourcingHandlerImpl;
import com.vilson.cqrs.core.db.handlers.EventSourcingHandlerIntf;
import com.vilson.user.cmd.db.domain.UserAggregate;
import org.springframework.stereotype.Service;

@Service
public class UserEventSourcingHandler extends BaseEventSourcingHandlerImpl<UserAggregate> implements EventSourcingHandlerIntf<UserAggregate> {
    @Override
    public UserAggregate newAggregate(){
        return new UserAggregate();
    }

    @Override
    public boolean canUseAggregate(UserAggregate aggregate) {
        return aggregate.getActive();
    }
}