package com.vilson.user.query.api.queries.handlers;

import com.vilson.user.query.api.queries.FindAllUsersQuery;
import com.vilson.user.query.api.queries.FindExternalProjectByUserQuery;
import com.vilson.user.query.db.domain.UserEntity;
import com.vilson.user.query.db.domain.UserExternalProject;
import com.vilson.cqrs.query.db.domain.BaseEntity;
import com.vilson.user.query.db.repository.UserEntityRepositoryIntf;
import com.vilson.user.query.db.repository.UserExternalProjectRepositoryIntf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QueryHandler implements QueryHandlerIntf {
    @Autowired
    private UserEntityRepositoryIntf userEntityRepositoryIntf;
    @Autowired
    private UserExternalProjectRepositoryIntf userExternalProjectRepositoryIntf;

    @Override
    public List<BaseEntity> handle(FindAllUsersQuery query) {
        Iterable<UserEntity> userIterable = userEntityRepositoryIntf.findAll();
        List<BaseEntity> userList = new ArrayList<>();
        userIterable.forEach(userList::add);
        return userList;
    }

    @Override
    public List<BaseEntity> handle(FindExternalProjectByUserQuery query) {
        Iterable<UserExternalProject> userExternalProjectIterable = userExternalProjectRepositoryIntf.findByUserId(query.getUser_id());
        List<BaseEntity> userExternalProjectList = new ArrayList<>();
        userExternalProjectIterable.forEach(userExternalProjectList::add);
        return userExternalProjectList;
    }
}
