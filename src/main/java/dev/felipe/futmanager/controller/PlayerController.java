package dev.felipe.futmanager.controller;

import dev.felipe.futmanager.config.security.annotations.CanReadPlayer;
import dev.felipe.futmanager.config.security.annotations.CanWritePlayer;
import dev.felipe.futmanager.controller.request.CreatePlayerRequest;
import dev.felipe.futmanager.controller.response.PlayerDetailResponse;
import dev.felipe.futmanager.controller.response.PlayerResponse;
import dev.felipe.futmanager.service.CreatePlayerService;
import dev.felipe.futmanager.service.FindPlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/player")
@RequiredArgsConstructor
public class PlayerController {

    private final FindPlayerService findPlayerService;
    private final CreatePlayerService createPlayerService;

    @CanReadPlayer
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<PlayerResponse> findAll(Pageable pageable) {
        return findPlayerService.findAll(pageable);
    }

    @CanReadPlayer
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public PlayerDetailResponse findById(@PathVariable Long id) {
        return findPlayerService.findById(id);
    }

    @CanWritePlayer
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlayerResponse create(@Valid @RequestBody CreatePlayerRequest request) {
        return createPlayerService.execute(request);
    }
}
