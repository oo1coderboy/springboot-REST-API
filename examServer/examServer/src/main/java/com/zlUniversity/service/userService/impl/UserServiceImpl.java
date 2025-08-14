package com.zlUniversity.service.userService.impl;

import com.zlUniversity.entity.User;
import com.zlUniversity.entity.UserRole;
import com.zlUniversity.repository.RoleRepository;
import com.zlUniversity.repository.UserRepository;
import com.zlUniversity.service.userService.UserService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    @Override
    public User createUser(User user, Set<UserRole>userRoles) throws Exception {
        User localUser=this.userRepository.findByUsername(user.getUsername());
        if(localUser!=null){
            System.out.println("User already exist!");
            throw new Exception("User already exist !!");
        } else {
            // 1. first save the roles
            for (UserRole ur:userRoles) {
                roleRepository.save(ur.getRole());
            }
            user.getUserRoles().addAll(userRoles);
            localUser = this.userRepository.save(user);
        }

        return localUser;
    }

    @Override
    public User getUserByUsername(String username) {
        return this.userRepository.findByUsername(username);
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = this.userRepository.findAll();
        return users;
    }

    @Override
    public User getUserByFirstName(String name) {
        return this.userRepository.findUserByFirstName(name);
    }

    @Override
    public void deleteByUsername(String username) {
        this.userRepository.deleteByUsername(username);
    }

    @Override
    public void deleteUserById(Long id) {
        this.userRepository.deleteById(id);
    }

}
