package com.travelpack.controller;

import com.travelpack.dto.request.PackingRequestDTO;
import com.travelpack.dto.response.ApiResponseDTO;
import com.travelpack.dto.response.PackingListResponseDTO;
import com.travelpack.service.PackingService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/packing")
@Slf4j
public class PackingController {

    @Autowired
    private PackingService packingService;

    @PostMapping("/generate")
    public ResponseEntity<ApiResponseDTO<PackingListResponseDTO>> generatePackingList(
            @Valid @RequestBody PackingRequestDTO request) {

        log.info("Received packing request for {} ({})", request.getCity(), request.getActivityType());

        try {
            PackingListResponseDTO response = packingService.generatePackingList(request);
            return ResponseEntity.ok(ApiResponseDTO.success(response));
        } catch (Exception e) {
            log.error("Error generating packing list: {}", e.getMessage(), e);
            return ResponseEntity.status(500)
                    .body(ApiResponseDTO.error("Failed to generate packing list: " + e.getMessage()));
        }
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("🚀 Packing API is working!");
    }
}