package com.ryan.workshop_mongodb.service;

import com.ryan.workshop_mongodb.domain.User;
import com.ryan.workshop_mongodb.dto.UserDTO;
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

    public User insert(User obj) {
        return userRepository.insert(obj);
    }

    public User fromDTO(UserDTO dto) {
        return new User(dto.getId(), dto.getName(), dto.getEmail());
    }

    public void delete(String id) {
        User obj = findById(id);
        userRepository.delete(obj);
    }

    public User update(User obj) {
        User newObj = findById(obj.getId());
        newObj.setName(obj.getName());
        newObj.setEmail(obj.getEmail());

        return userRepository.save(newObj);
    }
}
