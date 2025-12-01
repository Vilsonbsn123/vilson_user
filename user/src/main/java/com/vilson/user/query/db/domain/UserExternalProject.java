package com.vilson.user.query.db.domain;

import com.vilson.cqrs.query.db.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity(name = "tb_user_external_project")
public class UserExternalProject extends BaseEntity {
    @Id
    private String id;
    private String user_id;
    private String name;
}
