package com.project.mediconnect.dao;

import com.project.mediconnect.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDao extends JpaRepository<User, Long> {

    public User findByUsername(String username);
}
