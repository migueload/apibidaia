package com.bidaia.apihotel.dto.hotel.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class HotelDTO {

    @JsonProperty("Address")
    private String address;

    @JsonProperty("CheckIn")
    private String checkIn;

    @JsonProperty("CheckOut")
    private String checkOut;

    @JsonProperty("HotelCode")
    private String hotelCode;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("RoomTypes")
    private List<RoomTypeDTO> roomTypes;
}
