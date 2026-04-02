package dev.felipe.futmanager.service;

import dev.felipe.futmanager.controller.request.CreateUserRequest;
import dev.felipe.futmanager.controller.response.UserResponse;
import dev.felipe.futmanager.entity.Scope;
import dev.felipe.futmanager.entity.User;
import dev.felipe.futmanager.exceptions.ResourceAlreadyExistsException;
import dev.felipe.futmanager.mapper.UserMapper;
import dev.felipe.futmanager.repository.UserRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Builder
@Service
@RequiredArgsConstructor
public class CreateUserService {

    private final UserRepository userRepository;
    private final FindScopeService findScopeService;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponse execute(CreateUserRequest request) {
        if(userRepository.existsByEmail(request.getEmail()))
            throw new ResourceAlreadyExistsException("Já existe um usuário com o email: " + request.getEmail());

        List<Scope> scopes = request.getScopes().stream()
                .map(findScopeService::findById)
                .toList();

        User newUser = userMapper.toEntity(request);
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setScopes(scopes);
        User user = userRepository.save(newUser);
        return userMapper.toResponse(user);
    }
}
