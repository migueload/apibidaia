package com.bidaia.apihotel.dto.hotel.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CancelPolicyInfoDTO {

    @JsonProperty("Amount")
    private double amount;

    @JsonProperty("CurrencyCode")
    private String currencyCode;

    @JsonProperty("EndDateTime")
    private String endDateTime;

    @JsonProperty("From")
    private String from;

    @JsonProperty("StartDateTime")
    private String startDateTime;

    @JsonProperty("To")
    private String to;


}
