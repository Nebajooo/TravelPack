package com.travelpack.service;

import com.travelpack.dto.request.PackingRequestDTO;
import com.travelpack.dto.response.PackingListResponseDTO;

public interface PackingService {
    PackingListResponseDTO generatePackingList(PackingRequestDTO request);
}