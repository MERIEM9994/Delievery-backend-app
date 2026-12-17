package com.nextrack.delivery_service.dto;

import com.nextrack.delivery_service.model.Delivery;
import com.nextrack.delivery_service.model.DeliveryStatus;

import java.time.Instant;

public record DeliveryResponse(
        Long id,
        String senderName,
        String recipientName,
        String pickupAddress,
        String deliveryAddress,
        String packageDescription,
        DeliveryStatus status,
        Instant createdAt
) {
    public static DeliveryResponse from(Delivery delivery) {
        return new DeliveryResponse(
                delivery.getId(),
                delivery.getSenderName(),
                delivery.getRecipientName(),
                delivery.getPickupAddress(),
                delivery.getDeliveryAddress(),
                delivery.getPackageDescription(),
                delivery.getStatus(),
                delivery.getCreatedAt()
        );
    }
}