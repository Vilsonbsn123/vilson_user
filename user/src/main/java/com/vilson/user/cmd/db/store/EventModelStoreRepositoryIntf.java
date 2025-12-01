package com.vilson.user.cmd.db.store;

import com.vilson.cqrs.cmd.db.repository.EventStoreRepositoryIntf;
import com.vilson.cqrs.cmd.db.domain.EventModel;
import org.springframework.stereotype.Repository;

@Repository
public interface EventModelStoreRepositoryIntf extends EventStoreRepositoryIntf<EventModel, String> {
}
