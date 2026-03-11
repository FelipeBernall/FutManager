package dev.felipe.futmanager.service;

import dev.felipe.futmanager.controller.response.StadiumResponse;
import dev.felipe.futmanager.repository.StadiumRepository;
import lombok.RequiredArgsConstructor;
import dev.felipe.futmanager.mapper.StadiumMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindStadiumService {

    private final StadiumRepository stadiumRepository;

    public Page<StadiumResponse> findAll(Pageable pageable){
        return  stadiumRepository.findAll(pageable)
                .map(stadium -> StadiumMapper.toStadiumResponse(stadium));
    }

}
