package dev.felipe.futmanager.controller.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder

@JsonPropertyOrder({ "id", "name", "city", "capacity", "urlImage" })
public class StadiumResponse {

    private Long id;
    private String name;
    private String city;
    private Integer capacity;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String urlImage;
}
