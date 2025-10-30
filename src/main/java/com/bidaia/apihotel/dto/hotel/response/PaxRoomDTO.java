package com.bidaia.apihotel.dto.hotel.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class PaxRoomDTO {

    @JsonProperty("Adults")
    private int adults;

    @JsonProperty("Children")
    private int children;

    @JsonProperty("ChildrenAges")
    private List<Integer> childrenAges;

    @JsonProperty("RoomCount")
    private int roomCount;
}
