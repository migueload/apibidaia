package com.bidaia.apihotel.service;

import org.springframework.http.ResponseEntity;

import com.bidaia.apihotel.dto.order.CancelBookingRequestDTO;
import com.bidaia.apihotel.dto.order.HotelBookingRequestDTO;
import com.bidaia.apihotel.dto.order.SearchBookingRequestDTO;

public interface IOrder {

    public ResponseEntity<String> create(HotelBookingRequestDTO hotelBookingRequestDTO);

    public ResponseEntity<String> cancel(CancelBookingRequestDTO cancelBookingRequestDTO);

    public ResponseEntity<String> search(SearchBookingRequestDTO searchBookingRequestDTO);
    
}
