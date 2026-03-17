package dev.felipe.futmanager.service;

import dev.felipe.futmanager.controller.request.CreatePlayerRequest;
import dev.felipe.futmanager.controller.response.PlayerResponse;
import dev.felipe.futmanager.entity.Player;
import dev.felipe.futmanager.mapper.PlayerMapper;
import dev.felipe.futmanager.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.PublicKey;

@Service
@RequiredArgsConstructor
public class CreatePlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;
    private final FindClubService findClubService;

    public PlayerResponse execute(CreatePlayerRequest request) {
        Player newPlayer = playerMapper.toEntity(request);
        newPlayer.setClub(findClubService.findById(request.getClubId()));
        Player savedPlayer = playerRepository.save(newPlayer);
        return playerMapper.toPlayerResponse(savedPlayer);
    }

}
