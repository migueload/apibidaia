package com.bidaia.apihotel.dto.order;

import java.util.List;

import com.bidaia.apihotel.dto.hotel.request.RequestHeaderDTO;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class HotelBookingRequestDTO {
    
    @JsonProperty("AgentRefID")
    private String agentRefID;
    
    @JsonProperty("CheckIn")
    private String checkIn;

    @JsonProperty("CheckOut")
    private String checkOut;

    @JsonProperty("ContactInfo")
    private ContactInfo contactInfo;

    @JsonProperty("CurrencyCode")
    private String currencyCode;

    @JsonProperty("HotelCode")
    private Integer hotelCode;

    @JsonProperty("PaxRooms")
    private List<PaxRoom> paxRooms;

    @JsonProperty("RateCode")
    private String rateCode;
    
    @JsonProperty("RequestHeader")
    private RequestHeaderDTO requestHeader;

    @JsonProperty("SpecialRequest")
    private String specialRequest;
    
    @JsonProperty("TotalPrice")
    private Double totalPrice;

    @Data
    public static class ContactInfo {
        
        @JsonProperty("Email")
        private String email;

        @JsonProperty("FirstName")
        private String firstName;
        
        @JsonProperty("LastName")
        private String lastName;
        
        @JsonProperty("PhoneNo")
        private String phoneNo;
    }

    @Data
    public static class PaxRoom {
       
        @JsonProperty("Adults")
        private Integer adults;
        
        @JsonProperty("Children")
        private Integer children;
        
        @JsonProperty("ChildrenAges")
        private List<Integer> childrenAges;
        
        @JsonProperty("PaxNames")
        private List<PaxName> paxNames;
        
        @JsonProperty("RoomCount")
        private Integer roomCount;
    }

    @Data
    public static class PaxName {
        
        @JsonProperty("FirstName")
        private String firstName;

        @JsonProperty("LastName")
        private String lastName;

        @JsonProperty("Type")
        private String type;
    }
}
