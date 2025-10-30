package com.bidaia.apihotel.dto.hotel.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RequestHeaderDTO {

    @JsonProperty("AgentCode")
    private String agentCode;

    @JsonProperty("Password")
    private String password;

    @JsonProperty("RequestTime")
    private String requestTime;

    @JsonProperty("TransactionID")
    private String transactionID;

    @JsonProperty("UserName")
    private String userName;

}