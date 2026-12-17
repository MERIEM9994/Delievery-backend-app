package com.nextrack.delivery_service.controller;

import com.nextrack.delivery_service.dto.DeliveryRequest;
import com.nextrack.delivery_service.dto.DeliveryResponse;
import com.nextrack.delivery_service.service.DeliveryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @PostMapping
    public ResponseEntity<DeliveryResponse> create(@Valid @RequestBody DeliveryRequest request) {
        DeliveryResponse created = deliveryService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public List<DeliveryResponse> findAll() {
        return deliveryService.findAll();
    }

    @GetMapping("/{id}")
    public DeliveryResponse findById(@PathVariable Long id) {
        return deliveryService.findById(id);
    }

    @PutMapping("/{id}")
    public DeliveryResponse update(@PathVariable Long id,
                                   @Valid @RequestBody DeliveryRequest request) {
        return deliveryService.update(id, request);
    }

    @PatchMapping("/{id}/cancel")
    public DeliveryResponse cancel(@PathVariable Long id) {
        return deliveryService.cancel(id);
    }
}