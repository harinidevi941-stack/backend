package com.examly.springapp.service;

import com.examly.springapp.model.User;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
// public class UserService {

//     @Autowired
//     private UserRepo userRepo;

//     public User addUser(User user) {
//         return userRepo.save(user);
//     }

//     public List<User> getAllUsers() {
//         return userRepo.findAll();
//     }

//     public Page<User> getAllUsers(Pageable pageable) {
//         return userRepo.findAll(pageable);
//     }

//     public User getUserById(Long id) {
//         return userRepo.findById(id).orElse(null);
//     }

//    public User updateUser(Long id, User user) {

//     User existing = userRepo.findById(id).orElse(null);

//     if (existing != null) {
//         existing.setUsername(user.getUsername());
//         existing.setEmail(user.getEmail());
//         existing.setFullName(user.getFullName());
//         existing.setRole(user.getRole());

//         return userRepo.save(existing);
//     } else {
//         return null;
//     }
// }
// public Page<User> getUsersWithPagination(int page,int pageSize){
//     Pageable pageable=PageRequest.of(page,pageSize,Sort.by("id").ascending());
//     return userRepo.findAll((pageable));
// }


//     public List<User> getUsersByRole(String role) {
//         return userRepo.findByRole(role);
//     }

//     public User getUserByEmail(String email) {
//         return userRepo.findByEmail(email).orElse(null);
//     }
// }

public interface UserService {
    User addUser(User user);
    List<User> getAllUsers();
    User getUserById(int id);
    User updateUser(int id, User user);
    Page<User> getUsersWithPagination(int page, int size);
    List<User> getUsersByRole(String role);
    User getUserByEmail(String email);
    User getUsersByEmail(String email);
}