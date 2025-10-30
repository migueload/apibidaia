package com.bidaia.apihotel.dto.region.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RegionListResultDTO {

    @JsonProperty("Regions")
    private List<RegionDTO> regions;
}
