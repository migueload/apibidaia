package com.bidaia.apihotel.service;

import com.bidaia.apihotel.dto.region.request.CountryRequestDTO;
import com.bidaia.apihotel.dto.region.response.RegionResponseDTO;

public interface IRegion {
    
    public RegionResponseDTO getList(CountryRequestDTO request);
    
}
