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
@Entity(name = "tb_user")
public class UserEntity extends BaseEntity {
    @Id
    private String id;
    private String name;
    private String email;
    private String password;
}
