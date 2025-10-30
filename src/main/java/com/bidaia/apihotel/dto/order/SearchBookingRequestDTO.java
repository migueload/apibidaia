package com.bidaia.apihotel.dto.order;

import com.bidaia.apihotel.dto.hotel.request.RequestHeaderDTO;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class SearchBookingRequestDTO {
    
    @JsonProperty("AgentRefID")
    private String agentRefID;

    @JsonProperty("RequestHeader")
    private RequestHeaderDTO requestHeader;
}
