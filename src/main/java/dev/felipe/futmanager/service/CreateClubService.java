package dev.felipe.futmanager.service;

import dev.felipe.futmanager.controller.request.CreateClubRequest;
import dev.felipe.futmanager.controller.response.ClubDetailResponse;
import dev.felipe.futmanager.entity.Club;
import dev.felipe.futmanager.mapper.ClubMapper;
import dev.felipe.futmanager.repository.ClubRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.hibernate.type.descriptor.java.ObjectArrayJavaType;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CreateClubService {

    private final ClubRepository clubRepository;
    private final ClubMapper clubMapper;

    private final FindStadiumService findStadiumService;

    public ClubDetailResponse execute(CreateClubRequest request){
        Club newClub = clubMapper.toEntity(request);
        if(Objects.nonNull(newClub.getStadium())){
            newClub.setStadium(findStadiumService.findById(newClub.getStadium().getId()));
        }
        Club savedClub = clubRepository.save(newClub);
        return clubMapper.toClubDetailResponse(savedClub);
    }
}
