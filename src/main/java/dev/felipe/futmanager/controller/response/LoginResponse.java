package dev.felipe.futmanager.controller.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class LoginResponse {

    private String acessToken;
    private Long expiresIn;
}
