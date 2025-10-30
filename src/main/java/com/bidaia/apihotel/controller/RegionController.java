package com.bidaia.apihotel.controller;

import com.bidaia.apihotel.dto.region.request.CountryRequestDTO;
import com.bidaia.apihotel.dto.region.response.RegionResponseDTO;
import com.bidaia.apihotel.service.IRegion;
import com.bidaia.apihotel.service.ParametroTourMindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**Controlador de Regiones o Ciudades */

@RestController
@RequestMapping("/api/v1/region")
public class RegionController {

    @Autowired
    private IRegion regionService;

     @Autowired
    private ParametroTourMindService paramService;

    @PostMapping("/list")
    public RegionResponseDTO getList(
         @RequestHeader("x-api-key") String apiKey, 
         @RequestBody CountryRequestDTO request) {
         if (!paramService.validarApiKey(apiKey)) {
            return null;
        }else{
            return regionService.getList(request);
        }
    }
    
}
