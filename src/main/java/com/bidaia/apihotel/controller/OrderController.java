package com.bidaia.apihotel.controller;

import com.bidaia.apihotel.dto.order.CancelBookingRequestDTO;
import com.bidaia.apihotel.dto.order.HotelBookingRequestDTO;
import com.bidaia.apihotel.dto.order.SearchBookingRequestDTO;
import com.bidaia.apihotel.service.IOrder;
import com.bidaia.apihotel.service.ParametroTourMindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**Controlador de Ordenes */

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {

    @Autowired
    private IOrder orderService;

    @Autowired
    private ParametroTourMindService paramService;

    @PostMapping("/create")
    public ResponseEntity<String> create(
        @RequestHeader("x-api-key") String apiKey, 
        @RequestBody HotelBookingRequestDTO hotelBookingRequestDTO) {

        if (!paramService.validarApiKey(apiKey)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Acceso Restringido");
        }else{
            return orderService.create(hotelBookingRequestDTO);
        }

    }

    @PostMapping("/cancel")
    public ResponseEntity<String> cancel(
        @RequestHeader("x-api-key") String apiKey, 
        @RequestBody  CancelBookingRequestDTO cancelBookingRequestDTO) {
        
        if (!paramService.validarApiKey(apiKey)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Acceso Restringido");
        }else{
            return orderService.cancel(cancelBookingRequestDTO);
        }
    }

    @PostMapping("/search")
    public ResponseEntity<String>  search(
        @RequestHeader("x-api-key") String apiKey, 
        @RequestBody SearchBookingRequestDTO searchBookingRequestDTO) {
        
        if (!paramService.validarApiKey(apiKey)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Acceso Restringido");
        }else{
            return orderService.search(searchBookingRequestDTO);
        }
    }
    
}
