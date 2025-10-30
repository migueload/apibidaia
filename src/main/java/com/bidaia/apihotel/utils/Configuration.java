package com.bidaia.apihotel.utils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Configuration {

    @Value("${api.url_hotelDetail}")
    private String urlHotelDetail;

     @Value("${api.url_hotelList}")
    private String urlHotelList;
    
}
