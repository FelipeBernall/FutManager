package dev.felipe.futmanager.mapper;

import dev.felipe.futmanager.controller.request.CreateClubRequest;
import dev.felipe.futmanager.controller.response.ClubDetailResponse;
import dev.felipe.futmanager.controller.response.ClubResponse;
import dev.felipe.futmanager.entity.Club;
import dev.felipe.futmanager.repository.ClubRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClubMapper {

    ClubResponse toClubResponse(Club club);

    ClubDetailResponse toClubDetailResponse(Club club);

    @Mapping(target = "stadium.id", source = "stadiumId")
    Club toEntity(CreateClubRequest request);
}
