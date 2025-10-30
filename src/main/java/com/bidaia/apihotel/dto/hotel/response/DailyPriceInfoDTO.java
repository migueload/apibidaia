package com.bidaia.apihotel.dto.hotel.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class DailyPriceInfoDTO {

    @JsonProperty("Count")
    private int count;

    @JsonProperty("Date")
    private String date;

    @JsonProperty("Price")
    private double price;

 
}
