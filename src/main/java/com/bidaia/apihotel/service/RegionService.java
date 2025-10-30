package com.bidaia.apihotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bidaia.apihotel.dto.hotel.request.RequestHeaderDTO;
import com.bidaia.apihotel.dto.region.request.CountryRequestDTO;
import com.bidaia.apihotel.dto.region.response.RegionResponseDTO;

@Service
public class RegionService implements IRegion{
     
     @Value("${api.url_hotelRegionList}")
    private String URL_HOTEL_LIST;
      
    @Autowired
    private ParametroTourMindService param_tourmind;

    private final RestTemplate restTemplate;

    public RegionService(RestTemplate restTemplate){
         this.restTemplate = restTemplate;
    } 

    //** Metodo del Api que permite Consumir o consultar la lista de lasregiones o ciudades mediante la abreviatura del pais ***/

    @Async
    public RegionResponseDTO getList(CountryRequestDTO request){
        if (request.getRequestHeader() == null) {
            request.setRequestHeader(new RequestHeaderDTO());
        }

         request.getRequestHeader().setAgentCode(param_tourmind.getParam("conexion_tourmind", "agent_code"));
        request.getRequestHeader().setUserName(param_tourmind.getParam("conexion_tourmind", "username"));
        request.getRequestHeader().setPassword(param_tourmind.getParam("conexion_tourmind", "password"));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<CountryRequestDTO> entity = new HttpEntity<>(request, headers);

        ResponseEntity<RegionResponseDTO> response = restTemplate.exchange(
                URL_HOTEL_LIST,
                HttpMethod.POST,
                entity,
                RegionResponseDTO.class
        );

        return response.getBody();
    }
}

