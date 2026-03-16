package dev.felipe.futmanager.controller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateClubRequest {

    @NotBlank
    private String name;
    @NotNull
    private LocalDate founded;
    private String urlImage;
    private Long stadiumId;
}
