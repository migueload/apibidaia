package com.bidaia.apihotel.dto.region.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RegionDTO {

    @JsonProperty("RegionID")
    private String regionID;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("RegionNameLong")
    private String regionNameLong;


    @JsonProperty("CountryCode")
    private String countryCode;

}
