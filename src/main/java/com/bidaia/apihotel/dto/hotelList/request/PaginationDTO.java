package com.bidaia.apihotel.dto.hotelList.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class PaginationDTO {

    @JsonProperty("PageIndex")
    private Integer pageIndex;

    @JsonProperty("PageSize")
    private Integer pageSize;
}
