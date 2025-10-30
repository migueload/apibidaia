package com.bidaia.apihotel.dto.hotel.request;

import java.util.List;

import com.bidaia.apihotel.dto.hotel.response.PaxRoomDTO;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class HotelRequestDTO {

    @JsonProperty("CheckIn")
    private String checkIn;

    @JsonProperty("CheckOut")
    private String checkOut;

    @JsonProperty("HotelCodes")
    private List<Integer> hotelCodes;

    @JsonProperty("Nationality")
    private String nationality;

    @JsonProperty("PaxRooms")
    private List<PaxRoomDTO> paxRooms;

    @JsonProperty("RateCode")
    private String rateCode;

    @JsonProperty("RequestHeader")
    private RequestHeaderDTO requestHeader;

    
}
