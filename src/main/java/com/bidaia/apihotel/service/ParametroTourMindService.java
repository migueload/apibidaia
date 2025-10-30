package com.bidaia.apihotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bidaia.apihotel.repository.ParametroTourMindRepository;

@Service
public class ParametroTourMindService {

   @Autowired
    private ParametroTourMindRepository parametroRepository;

    public String getParam(String clave, String nombre) {
        return parametroRepository.getValor(clave, nombre);
    }

    public boolean validarApiKey(String apiKey) {
        return parametroRepository.countApiKey(apiKey) > 0;
    }
}