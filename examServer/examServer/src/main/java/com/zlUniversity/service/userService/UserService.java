package com.zlUniversity.service.userService;

import com.zlUniversity.entity.User;
import com.zlUniversity.entity.UserRole;

import java.util.List;
import java.util.Set;

public interface UserService {
     User createUser(User user, Set<UserRole> userRoles) throws Exception ;
     User getUserByUsername(String username);
     List<User> getAllUsers();
     User getUserByFirstName(String name);
     void deleteByUsername(String username);
     void deleteUserById(Long id);
}
