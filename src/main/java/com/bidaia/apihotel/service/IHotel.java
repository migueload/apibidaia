package com.bidaia.apihotel.service;

import org.springframework.http.ResponseEntity;

import com.bidaia.apihotel.dto.hotel.request.HotelRequestDTO;
import com.bidaia.apihotel.dto.hotel.response.HotelResponseDTO;
import com.bidaia.apihotel.dto.hotelList.request.HotelListRequestDTO;

public interface IHotel {

     public HotelResponseDTO getDetail(HotelRequestDTO request);

     public ResponseEntity<String> getList(HotelListRequestDTO request);
    
}
