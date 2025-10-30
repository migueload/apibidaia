package com.bidaia.apihotel.dto.region.response;

import com.bidaia.apihotel.dto.hotel.response.ResponseHeaderDTO;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RegionResponseDTO {

    @JsonProperty("ResponseHeader")
    private ResponseHeaderDTO responseHeader;

    @JsonProperty("RegionListResult")
    private RegionListResultDTO regionListResult;

   
}
