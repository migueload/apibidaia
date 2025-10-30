package com.bidaia.apihotel.dto.hotel.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ResponseHeaderDTO {

    @JsonProperty("ResponseTime")
    private String responseTime;

    @JsonProperty("TransactionID")
    private String transactionID;
}
