package dev.felipe.futmanager.service;

import dev.felipe.futmanager.controller.response.PlayerDetailResponse;
import dev.felipe.futmanager.controller.response.PlayerResponse;
import dev.felipe.futmanager.exceptions.ResourceNotFoundException;
import dev.felipe.futmanager.mapper.PlayerMapper;
import dev.felipe.futmanager.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FindPlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;

    public Page<PlayerResponse> findAll(Pageable pageable) {
        return playerRepository.findAll(pageable)
                .map(playerMapper::toPlayerResponse);
    }

    public PlayerDetailResponse findById(Long id) {
        return playerRepository.findById(id)
                .map(playerMapper::toPlayerDetailResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Não existe jogador com o id informado: " + id));
    }

    public List<PlayerResponse> findByClubId(Long clubId) {
        return playerRepository.findByClubId(clubId)
                .stream()
                .map(playerMapper::toPlayerResponse)
                .toList();
    }
}
