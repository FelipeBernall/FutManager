package dev.felipe.futmanager.controller;

import dev.felipe.futmanager.controller.request.LoginRequest;
import dev.felipe.futmanager.controller.response.LoginResponse;
import dev.felipe.futmanager.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoginResponse login(@RequestBody LoginRequest request) {
         return loginService.login(request);
    }
}
