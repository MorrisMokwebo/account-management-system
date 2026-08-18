package com.mainstream.accountmanagementsystem.dao;

import com.mainstream.accountmanagementsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    User findByIdentityNumber(String identityNumber);
}
