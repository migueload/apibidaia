package com.bidaia.apihotel.dto.hotel.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class HotelResponseDTO {

    @JsonProperty("Error")
    private ErrorDTO error;

    @JsonProperty("Hotels")
    private List<HotelDTO> hotels;

    @JsonProperty("ResponseHeader")
    private ResponseHeaderDTO responseHeader;

    
}

