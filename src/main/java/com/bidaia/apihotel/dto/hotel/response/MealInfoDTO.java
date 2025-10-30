package com.bidaia.apihotel.dto.hotel.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class MealInfoDTO {

    @JsonProperty("MealCount")
    private int mealCount;

    @JsonProperty("MealType")
    private String mealType;

 
}
