package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController
// @RequestMapping("/api/users")
// public class UserController {

//     @Autowired
//     private UserService userService;

   
//     @PostMapping
//     public ResponseEntity<User> addUser(@RequestBody User user) {
//        User saved = userService.addUser(user);

//  return new ResponseEntity<>(saved, HttpStatus.CREATED);
//     }

    
//     @GetMapping
//     public ResponseEntity<List<User>> getAllUsers() {

//         List<User> users = userService.getAllUsers();

//         return new ResponseEntity<>(users, HttpStatus.OK);
//     }

    
//     @GetMapping("/page/{page}/{size}")
//     public Page<User> getUsersPage(@PathVariable int page, @PathVariable int size) {

//         PageRequest pageRequest = PageRequest.of(page, size);

//         return userService.getAllUsers(pageRequest);
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<User> getUserById(@PathVariable Long id) {

//         User user = userService.getUserById(id);

//         if (user == null) {
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }

//         return new ResponseEntity<>(user, HttpStatus.OK);
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<User> updateUser(@PathVariable Long id,
//                                            @RequestBody User user) {

//         User updated = userService.updateUser(id, user);

//         if (updated == null) {
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }

//         return new ResponseEntity<>(updated, HttpStatus.OK);
//     }

    
//     @GetMapping("/role/{role}")
//     public ResponseEntity<?> getUsersByRole(@PathVariable String role) {

//         List<User> users = userService.getUsersByRole(role);

//         if (users.isEmpty()) {
//             return new ResponseEntity<>(
//                     "No users found with role: " + role,
//                     HttpStatus.NOT_FOUND
//             );
//         }

//         return new ResponseEntity<>(users, HttpStatus.OK);
//     }

    
//     @GetMapping("/email/{email}")
//     public ResponseEntity<?> getUserByEmail(@PathVariable String email) {

//         User user = userService.getUserByEmail(email);

//         if (user == null) {
//             return new ResponseEntity<>(
//                     "User not found with email: " + email,
//                     HttpStatus.NOT_FOUND
//             );
//         }

//         return new ResponseEntity<>(user, HttpStatus.OK);
//     }
// }

// @RestController
// @RequestMapping("/api/users")
// public class UserController {

//     @Autowired
//     private UserService userService;

  
//     @PostMapping
//     public ResponseEntity<User> addUser(@RequestBody User user) {
//         return new ResponseEntity<>(userService.addUser(user), HttpStatus.CREATED);
//     }
// }

//     @GetMapping
//     public List<User> getAllUsers() {
//         return userService.getAllUsers();
//     }
//     @GetMapping("/{id}")
//     public User getUserById(@PathVariable int id) {
//         return userService.getUserById(id);
//     }

//     @PutMapping("/{id}")
//     public User updateUser(@PathVariable int id, @RequestBody User user) {
//         return userService.updateUser(id, user);
//     }
// }

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Day 8 - Add user
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User saved= userService.addUser(user);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Day 8 - Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Day 9 - Pagination
    @GetMapping("/page/{page}/{size}")
    public Page<User> getUsersPage(@PathVariable int page, @PathVariable int size) {
        return userService.getUsersWithPagination(page, size);
    }

    // Day 8 - Get by id
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userService.getUserById(id);
    }

    // Day 8 - Update user
    @PutMapping("/{id}")
    public User updateUser(@PathVariable int id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    // Day 12 - Get users by role
    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
        List<User> users = userService.getUsersByRole(role);

        if (users.isEmpty()) {
            return new ResponseEntity<>("No users found with role: " + role, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    // Day 12 - Get user by email
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);

        if (user == null) {
            return new ResponseEntity<>("User not found with email: " + email, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
}

