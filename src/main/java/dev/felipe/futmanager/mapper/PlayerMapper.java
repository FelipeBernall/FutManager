package dev.felipe.futmanager.mapper;

import dev.felipe.futmanager.controller.request.CreatePlayerRequest;
import dev.felipe.futmanager.controller.response.PlayerDetailResponse;
import dev.felipe.futmanager.controller.response.PlayerResponse;
import dev.felipe.futmanager.entity.Player;
import dev.felipe.futmanager.enums.Position;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface PlayerMapper {

    @Mapping(target = "position", source = "position", qualifiedByName = "enumToString")
    PlayerResponse toPlayerResponse(Player player);

    @Mapping(target = "position", source = "position", qualifiedByName = "enumToString")
    PlayerDetailResponse toPlayerDetailResponse(Player player);

    @Mapping(target = "club.id", source = "clubId")
    Player toEntity(CreatePlayerRequest request);

    @Named("enumToString")
    default String mapPositionToString(Position position) {
        return position != null ? position.getLabel() : null;
    }

}
