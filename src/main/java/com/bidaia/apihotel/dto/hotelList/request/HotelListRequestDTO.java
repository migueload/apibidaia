package com.bidaia.apihotel.dto.hotelList.request;

import java.util.List;

import com.bidaia.apihotel.dto.hotel.request.RequestHeaderDTO;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class HotelListRequestDTO {

    @JsonProperty("CountryCode")
    private String countryCode;

    @JsonProperty("HotelIds")
    private List<Integer> hotelIds;

    @JsonProperty("Pagination")
    private PaginationDTO pagination;

    @JsonProperty("RequestHeader")
    private RequestHeaderDTO requestHeader;
}
