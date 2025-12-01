package com.vilson.user.cmd.db.store;

import com.vilson.cqrs.cmd.db.store.BaseEventStoreImpl;
import com.vilson.user.cmd.db.domain.UserAggregate;
import org.springframework.stereotype.Service;

@Service
public class UserEventStore extends BaseEventStoreImpl<UserAggregate> {
    @Override
    public Class<UserAggregate> getAggregateClass(){
        return UserAggregate.class;
    }
}
