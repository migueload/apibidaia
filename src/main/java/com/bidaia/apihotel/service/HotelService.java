package com.bidaia.apihotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bidaia.apihotel.dto.hotel.request.HotelRequestDTO;
import com.bidaia.apihotel.dto.hotel.request.RequestHeaderDTO;
import com.bidaia.apihotel.dto.hotel.response.HotelResponseDTO;
import com.bidaia.apihotel.dto.hotelList.request.HotelListRequestDTO;


@Service
public class HotelService implements IHotel{
    
    
    @Autowired
    private ParametroTourMindService param_tourmind;

    @Value("${api.url_hotelDetail}")
    private String URL_HOTEL_DETAIL;

    @Value("${api.url_hotelList}")
    private String URL_HOTEL_LIST;


    private RestTemplate restTemplate = new RestTemplate();

    public void HotelServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    /*** Metodo del api que permite consumir los detalles de un hotel la dispibilidad de fechas y ocupacion***/
    @Override
    public HotelResponseDTO getDetail(HotelRequestDTO request) {
        

       if (request.getRequestHeader() == null) {
            request.setRequestHeader(new RequestHeaderDTO());
        }

        request.getRequestHeader().setAgentCode(param_tourmind.getParam("conexion_tourmind", "agent_code"));
        request.getRequestHeader().setUserName(param_tourmind.getParam("conexion_tourmind", "username"));
        request.getRequestHeader().setPassword(param_tourmind.getParam("conexion_tourmind", "password"));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<HotelRequestDTO> entity = new HttpEntity<>(request, headers);

        ResponseEntity<HotelResponseDTO> response = restTemplate.exchange(
                URL_HOTEL_DETAIL,
                HttpMethod.POST,
                entity,
                HotelResponseDTO.class
        );

        return response.getBody();
    }

    /*** Metodo del api que permite consumir una lista indeterminada de hoteles mediante un pais especifico y paginacion***/
    @Override
    public ResponseEntity<String> getList(HotelListRequestDTO request){
        
        if (request.getRequestHeader() == null) {
            request.setRequestHeader(new RequestHeaderDTO());
        }

        request.getRequestHeader().setAgentCode(param_tourmind.getParam("conexion_tourmind", "agent_code"));
        request.getRequestHeader().setUserName(param_tourmind.getParam("conexion_tourmind", "username"));
        request.getRequestHeader().setPassword(param_tourmind.getParam("conexion_tourmind", "password"));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<HotelListRequestDTO> entity = new HttpEntity<>(request, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                URL_HOTEL_LIST,
                HttpMethod.POST,
                entity,
                String.class
        );

        return response;
    }

}