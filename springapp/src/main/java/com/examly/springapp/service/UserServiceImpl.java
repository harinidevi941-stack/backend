package com.examly.springapp.service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public User addUser(User user) {
        return userRepo.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public User getUserById(int id) {
        return userRepo.findById(id).orElse(null);
    }

    @Override
    public User updateUser(int id, User user) {
        User existing = userRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setUsername(user.getUsername());
            existing.setEmail(user.getEmail());
            existing.setFullName(user.getFullName());
            existing.setRole(user.getRole());
            return userRepo.save(existing);
        }
        return null;
    }

    @Override
    public Page<User> getUsersWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return userRepo.findAll(pageable);
    }

    @Override
    public List<User> getUsersByRole(String role){
        return userRepo.findByRole(role);
    }
    
    @Override
    public List<User> getUsersByRole(String role){
        return userRepo.findByRole(role);
    }

}

