package com.bidaia.apihotel.dto.hotel.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RateInfoDTO {

    @JsonProperty("Allotment")
    private int allotment;

    @JsonProperty("CancelPolicyInfos")
    private List<CancelPolicyInfoDTO> cancelPolicyInfos;

    @JsonProperty("CurrencyCode")
    private String currencyCode;

    @JsonProperty("DailyPriceInfo")
    private List<DailyPriceInfoDTO> dailyPriceInfo;

    @JsonProperty("InvoiceInfo")
    private int invoiceInfo;

    @JsonProperty("MealInfo")
    private MealInfoDTO mealInfo;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("NameCN")
    private String nameCN;

    @JsonProperty("RateCode")
    private String rateCode;

    @JsonProperty("Refundable")
    private boolean refundable;

    @JsonProperty("TotalPrice")
    private double totalPrice;

    @JsonProperty("bedTypeDesc")
    private String bedTypeDesc;

    @JsonProperty("bedTypeDescCN")
    private String bedTypeDescCN;
}
