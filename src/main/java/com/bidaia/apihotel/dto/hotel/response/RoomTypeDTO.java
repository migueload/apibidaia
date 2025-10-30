package com.bidaia.apihotel.dto.hotel.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RoomTypeDTO {

    @JsonProperty("BedTypeDesc")
    private String bedTypeDesc;

    @JsonProperty("BedTypeDescCN")
    private String bedTypeDescCN;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("NameCN")
    private String nameCN;

    @JsonProperty("RateInfos")
    private List<RateInfoDTO> rateInfos;

    @JsonProperty("RoomTypeCode")
    private String roomTypeCode;


}
