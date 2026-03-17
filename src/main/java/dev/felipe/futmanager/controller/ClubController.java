package dev.felipe.futmanager.controller;

import dev.felipe.futmanager.controller.request.CreateClubRequest;
import dev.felipe.futmanager.controller.response.ClubDetailResponse;
import dev.felipe.futmanager.controller.response.ClubResponse;
import dev.felipe.futmanager.controller.response.PlayerResponse;
import dev.felipe.futmanager.entity.Club;
import dev.felipe.futmanager.mapper.ClubMapper;
import dev.felipe.futmanager.service.CreateClubService;
import dev.felipe.futmanager.service.FindClubService;
import dev.felipe.futmanager.service.FindPlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/club")
@RequiredArgsConstructor
public class ClubController {

    private final FindClubService findClubService;
    private final FindPlayerService findPlayerService;
    private final CreateClubService createClubService;
    private final ClubMapper clubMapper;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ClubResponse> findAll(Pageable pageable){
        return findClubService.findAll(pageable);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ClubDetailResponse findById(@PathVariable Long id){
        Club club = findClubService.findById(id);
        return clubMapper.toClubDetailResponse(club);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClubDetailResponse create(@Valid @RequestBody CreateClubRequest request){
        return createClubService.execute(request);
    }

    @GetMapping("/{id}/players")
    @ResponseStatus(HttpStatus.OK)
    public List<PlayerResponse> findPlayersByClubId(@PathVariable Long id) {
        return findPlayerService.findByClubId(id);
    }


}
