package com.plantscommunity.plants_backend.repository;

//用户各种功能的接口

import com.plantscommunity.plants_backend.entity.User;
import jakarta.transaction.Transactional;
import org.gradle.declarative.dsl.schema.DataProperty.PropertyMode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Repository;

//由于场景几乎不需要写操作
@Transactional
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    //根据用户名查询用户
    public User findByUsername(String username);
    //根据手机查询用户
    public User findByPhone(String phone);
    //创建用户
}
