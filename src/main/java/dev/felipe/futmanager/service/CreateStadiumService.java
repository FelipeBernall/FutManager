package dev.felipe.futmanager.service;

import dev.felipe.futmanager.controller.request.CreateStadiumRequest;
import dev.felipe.futmanager.controller.response.StadiumResponse;
import dev.felipe.futmanager.entity.Stadium;
import dev.felipe.futmanager.mapper.StadiumMapper;
import dev.felipe.futmanager.repository.StadiumRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateStadiumService {

    private final StadiumRepository stadiumRepository;
    private final StadiumMapper stadiumMapper;

    public StadiumResponse execute(CreateStadiumRequest request){
        Stadium savedStadium = stadiumRepository.save(StadiumMapper.toStadium(request));
        return StadiumMapper.toStadiumResponse(savedStadium);
    }

}
