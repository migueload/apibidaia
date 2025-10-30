package com.bidaia.apihotel.controller;

import com.bidaia.apihotel.dto.hotel.request.HotelRequestDTO;
import com.bidaia.apihotel.dto.hotel.response.HotelResponseDTO;
import com.bidaia.apihotel.dto.hotelList.request.HotelListRequestDTO;
import com.bidaia.apihotel.service.IHotel;
import com.bidaia.apihotel.service.ParametroTourMindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**Controlador de Hoteles */
@RestController
@RequestMapping("/api/v1/hotel")
public class HotelController {

    @Autowired
    private final IHotel hotelService;

    @Autowired
    private ParametroTourMindService paramService;


    public HotelController() {
        this.hotelService = null;
    }


    @GetMapping("/detail")
    public HotelResponseDTO getDetail(
         @RequestHeader("x-api-key") String apiKey,     
         @RequestBody HotelRequestDTO request) {
         if (!paramService.validarApiKey(apiKey)) {
            HotelResponseDTO h=new HotelResponseDTO();
            h.getError().setErrorMessage("Asceso Restringido");
            return h;
        }else{
            return hotelService.getDetail(request);
        }
    }


    @PostMapping("/list")
    public ResponseEntity<String> getList(
         @RequestHeader("x-api-key") String apiKey, 
         @RequestBody HotelListRequestDTO request) {
         if (!paramService.validarApiKey(apiKey)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Acceso Restringido");
        }else{
            return hotelService.getList(request);
        }
    }

    
}