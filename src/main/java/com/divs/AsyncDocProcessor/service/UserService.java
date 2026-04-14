package com.divs.AsyncDocProcessor.service;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.divs.AsyncDocProcessor.model.User;
import com.divs.AsyncDocProcessor.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean isPremiumUser(String userId) {
        Optional<User> user = userRepository.findById(userId);
        if(user.isPresent()) {
            return user.get().isPremium();
        }
        return false;
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }
}
