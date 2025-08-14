package com.coderboy.blogPost.repository;

import com.coderboy.blogPost.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
