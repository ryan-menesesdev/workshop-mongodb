package com.ryan.workshop_mongodb.service;

import com.ryan.workshop_mongodb.domain.User;
import com.ryan.workshop_mongodb.repository.UserRepository;
import org.springframework.stereotype.Service;

import com.ryan.workshop_mongodb.service.exception.ObjectNotFoundException;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(String id) {
        User obj = userRepository.findById(id).orElse(null);
        if(obj == null) {
            throw new ObjectNotFoundException("Object not found");
        }

        return obj;
    }
}
