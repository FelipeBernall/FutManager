package dev.felipe.futmanager.mapper;

import dev.felipe.futmanager.controller.request.CreateStadiumRequest;
import dev.felipe.futmanager.controller.response.StadiumResponse;
import dev.felipe.futmanager.entity.Stadium;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StadiumMapper {

    StadiumResponse toStadiumResponse(Stadium stadium);

    Stadium toStadium(CreateStadiumRequest request);
}
