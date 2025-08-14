package com.zlUniversity.controller;

import com.zlUniversity.entity.Role;
import com.zlUniversity.entity.User;
import com.zlUniversity.entity.UserRole;
import com.zlUniversity.service.userService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("")
    public ResponseEntity<User> createUser(@RequestBody User user) throws Exception {
        Set<UserRole> userRoles = new HashSet<>();

        for (UserRole incomingUserRole : user.getUserRoles()) {
            String roleName = incomingUserRole.getRole().getRoleName();

            // Optionally check for existing role in DB here
            Role role = new Role();
            role.setRoleName(roleName);

            UserRole userRole = new UserRole();
            userRole.setUser(user);
            userRole.setRole(role);

            userRoles.add(userRole);
        }

        User createdUser = userService.createUser(user, userRoles);
        return ResponseEntity.ok(createdUser);
    }

    // get user by username
    @GetMapping("/user/{username}")
    public ResponseEntity<User> findUserByUsername(@PathVariable("username") String username) {
        User fetchedUser = this.userService.getUserByUsername(username);
        return ResponseEntity.ok(fetchedUser);
    }

    // get all users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> res = this.userService.getAllUsers();
        return ResponseEntity.ok(res);
    }

    // get the user by firstname
    @GetMapping("/{name}")
    public ResponseEntity<User> getByName(@PathVariable("name") String name) {
        User user = this.userService.getUserByFirstName(name);
        return ResponseEntity.ok(user);
    }
    // deleting the user with the help of username
    @DeleteMapping("/delByUsername/{username}")
    public void deleteByUserName(@PathVariable("username") String username) {
        this.userService.deleteByUsername(username);
    }
    // deleting the user by userID
    @DeleteMapping("/del/{userId}")
    public void deleteUserById(@PathVariable("userId") Long id) {
        this.userService.deleteUserById(id);
    }
}
