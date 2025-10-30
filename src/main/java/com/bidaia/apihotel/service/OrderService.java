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

import com.bidaia.apihotel.dto.hotel.request.RequestHeaderDTO;
import com.bidaia.apihotel.dto.order.CancelBookingRequestDTO;
import com.bidaia.apihotel.dto.order.HotelBookingRequestDTO;
import com.bidaia.apihotel.dto.order.SearchBookingRequestDTO;

@Service
public class OrderService implements IOrder{

    @Value("${api.url_cancelOrder}")
    private String URL_CANCEL_ORDER;

    @Value("${api.url_searchOrder}")
    private String URL_SEARCH_ORDER;

    @Value("${api.url_orderCreate}")
    private String URL_CREATE_ORDER;

    private RestTemplate restTemplate = new RestTemplate();

    
    @Autowired
    private ParametroTourMindService param_tourmind;

    public void OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public ResponseEntity<String> create(HotelBookingRequestDTO request) {
        
        
        if (request.getRequestHeader() == null) {
            request.setRequestHeader(new RequestHeaderDTO());
        }

        request.getRequestHeader().setAgentCode(param_tourmind.getParam("conexion_tourmind", "agent_code"));
        request.getRequestHeader().setUserName(param_tourmind.getParam("conexion_tourmind", "username"));
        request.getRequestHeader().setPassword(param_tourmind.getParam("conexion_tourmind", "password"));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<HotelBookingRequestDTO> entity = new HttpEntity<>(request, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                URL_CANCEL_ORDER,
                HttpMethod.POST,
                entity,
                String.class
        );

        return response;
    }

    @Override
    public ResponseEntity<String> cancel(CancelBookingRequestDTO request) {
       if (request.getRequestHeader() == null) {
            request.setRequestHeader(new RequestHeaderDTO());
        }

       request.getRequestHeader().setAgentCode(param_tourmind.getParam("conexion_tourmind", "agent_code"));
        request.getRequestHeader().setUserName(param_tourmind.getParam("conexion_tourmind", "username"));
        request.getRequestHeader().setPassword(param_tourmind.getParam("conexion_tourmind", "password"));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<CancelBookingRequestDTO> entity = new HttpEntity<>(request, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                URL_CANCEL_ORDER,
                HttpMethod.POST,
                entity,
                String.class
        );

        return response;
    }

    @Override
    public ResponseEntity<String> search(SearchBookingRequestDTO request) {
       if (request.getRequestHeader() == null) {
            request.setRequestHeader(new RequestHeaderDTO());
        }

         request.getRequestHeader().setAgentCode(param_tourmind.getParam("conexion_tourmind", "agent_code"));
        request.getRequestHeader().setUserName(param_tourmind.getParam("conexion_tourmind", "username"));
        request.getRequestHeader().setPassword(param_tourmind.getParam("conexion_tourmind", "password"));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<SearchBookingRequestDTO> entity = new HttpEntity<>(request, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                URL_SEARCH_ORDER,
                HttpMethod.POST,
                entity,
                String.class
        );

        return response;
    }
    
}
