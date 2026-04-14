package com.divs.AsyncDocProcessor.controller;

import com.divs.AsyncDocProcessor.dto.CreateUser;
import com.divs.AsyncDocProcessor.model.User;
import com.divs.AsyncDocProcessor.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public User createUser(@RequestBody CreateUser createUser) {
        User user = new User();
        user.setEmail(createUser.getEmail());
        user.setPremium(createUser.isPremium());
        return userService.createUser(user);
    }
}
