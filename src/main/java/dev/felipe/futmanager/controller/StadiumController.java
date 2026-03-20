package dev.felipe.futmanager.controller;

import dev.felipe.futmanager.config.security.annotations.CanReadPlayer;
import dev.felipe.futmanager.config.security.annotations.CanReadStadium;
import dev.felipe.futmanager.config.security.annotations.CanWriteStadium;
import dev.felipe.futmanager.controller.request.CreateStadiumRequest;
import dev.felipe.futmanager.controller.response.StadiumResponse;
import dev.felipe.futmanager.entity.Stadium;
import dev.felipe.futmanager.service.CreateStadiumService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import dev.felipe.futmanager.service.FindStadiumService;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/stadium")
@RequiredArgsConstructor
public class StadiumController {

    private final FindStadiumService findStadiumService;
    private final CreateStadiumService createStadiumService;

    @CanReadStadium
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<StadiumResponse> finAll(Pageable pageable) {
        return findStadiumService.findAll(pageable);
    }

    @CanWriteStadium
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StadiumResponse create(@Valid @RequestBody CreateStadiumRequest request) {
        return createStadiumService.execute(request);
    }
}
