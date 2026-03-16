package dev.felipe.futmanager.service;

import dev.felipe.futmanager.controller.response.ClubResponse;
import dev.felipe.futmanager.entity.Club;
import dev.felipe.futmanager.exceptions.ResourceNotFoundException;
import dev.felipe.futmanager.mapper.ClubMapper;
import dev.felipe.futmanager.repository.ClubRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindClubService {

    private final ClubRepository clubRepository;
    private final ClubMapper clubMapper;

    public Page<ClubResponse> findAll (Pageable pageable){
        return clubRepository.findAll(pageable)
                .map(clubMapper::toClubResponse);
    }

    public Club findById (Long id){
        return clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Clube não encontrado com o ID: " + id));
    }
}
