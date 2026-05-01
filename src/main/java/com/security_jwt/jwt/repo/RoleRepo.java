package com.security_jwt.jwt.repo;

import com.security_jwt.jwt.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
//role entity type and its primary key's data type
public interface RoleRepo extends JpaRepository<Role,String> {
}
