package com.vilson.user.query.db.repository;

import com.vilson.cqrs.query.db.repository.BaseEntityRepositoryIntf;
import com.vilson.user.query.db.domain.UserExternalProject;

import java.util.*;

public interface UserExternalProjectRepositoryIntf extends BaseEntityRepositoryIntf<UserExternalProject, String> {
    List<UserExternalProject> findByUserId(String user_id);
}
