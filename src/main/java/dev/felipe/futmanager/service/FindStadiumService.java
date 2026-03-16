package dev.felipe.futmanager.service;

import dev.felipe.futmanager.controller.response.StadiumResponse;
import dev.felipe.futmanager.entity.Stadium;
import dev.felipe.futmanager.exceptions.ResourceNotFoundException;
import dev.felipe.futmanager.repository.StadiumRepository;
import lombok.RequiredArgsConstructor;
import dev.felipe.futmanager.mapper.StadiumMapper;
import org.hibernate.type.descriptor.jdbc.SmallIntJdbcType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindStadiumService {

    private final StadiumRepository stadiumRepository;
    private final StadiumMapper stadiumMapper;

    public Page<StadiumResponse> findAll(Pageable pageable){
        return stadiumRepository.findAll(pageable)
                .map(stadiumMapper::toStadiumResponse);
    }

    public Stadium findById (Long id){
        return stadiumRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Estádio não encontrado com o ID: " + id));
    }

}
