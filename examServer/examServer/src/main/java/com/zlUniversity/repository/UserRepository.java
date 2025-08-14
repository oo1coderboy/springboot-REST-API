package com.zlUniversity.repository;

import com.zlUniversity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByUsername(String username);

    User findUserByFirstName(String name);

    void deleteByUsername(String username);
}
