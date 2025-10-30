package com.bidaia.apihotel.dto.region.request;

import com.bidaia.apihotel.dto.hotel.request.RequestHeaderDTO;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CountryRequestDTO {

    @JsonProperty("CountryCode")
    private String countryCode;

    @JsonProperty("RequestHeader")
    private RequestHeaderDTO requestHeader;
}
