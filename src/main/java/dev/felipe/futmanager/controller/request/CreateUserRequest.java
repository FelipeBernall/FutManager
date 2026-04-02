package dev.felipe.futmanager.controller.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class CreateUserRequest {

    private String name;
    private String email;
    private String password;
    private List<Long> scopes;
}
