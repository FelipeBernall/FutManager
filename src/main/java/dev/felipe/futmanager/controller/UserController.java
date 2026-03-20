package dev.felipe.futmanager.controller;

import dev.felipe.futmanager.controller.request.CreateUserRequest;
import dev.felipe.futmanager.controller.response.UserResponse;
import dev.felipe.futmanager.service.CreateUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserService createUserService;

    @PostMapping
    public UserResponse create (@Valid @RequestBody CreateUserRequest request) {
        return createUserService.execute(request);
    }

}
