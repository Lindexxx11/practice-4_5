package com.example.task4.service;

import com.example.task4.model.User;
import com.example.task4.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            return userOptional.get();
        }
        return null;
    }

    public User createUser(User user) {
        if (user.getCreatedDate() == null) {
            user.setCreatedDate(LocalDate.now());
        }
        return userRepository.save(user);
    }

    public User updateUser(Long id, User user) {
        Optional<User> oldUserOptional = userRepository.findById(id);
        if (oldUserOptional.isPresent()) {
            User oldUser = oldUserOptional.get();
            oldUser.setName(user.getName());
            oldUser.setEmail(user.getEmail());
            return userRepository.save(oldUser);
        }
        return null;
    }

    public String deleteUser(Long id) {
        boolean exists = userRepository.existsById(id);
        if (exists) {
            userRepository.deleteById(id);
            return "User deleted";
        }
        return "User not found";
    }
}
