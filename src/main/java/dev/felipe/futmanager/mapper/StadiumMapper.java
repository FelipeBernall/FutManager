package dev.felipe.futmanager.mapper;

import dev.felipe.futmanager.controller.request.CreateStadiumRequest;
import dev.felipe.futmanager.controller.response.StadiumResponse;
import dev.felipe.futmanager.entity.Stadium;

public class StadiumMapper {

    public static StadiumResponse toStadiumResponse(Stadium stadium) {
        return StadiumResponse.builder()
                .id(stadium.getId())
                .name(stadium.getName())
                .city(stadium.getCity())
                .capacity(stadium.getCapacity())
                .urlImage(stadium.getUrl_img())
                .build();

    }

    public static  Stadium toStadium(CreateStadiumRequest request) {
        return Stadium.builder()
                .name(request.getName())
                .city(request.getCity())
                .capacity(request.getCapacity())
                .url_img(request.getUrlImage())
                .build();
    }
}
