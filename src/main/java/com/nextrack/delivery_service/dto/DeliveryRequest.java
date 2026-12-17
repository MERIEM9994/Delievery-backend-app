package com.nextrack.delivery_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DeliveryRequest(

        @NotBlank(message = "Le nom de l'expéditeur est obligatoire")
        @Size(max = 100)
        String senderName,

        @NotBlank(message = "Le nom du destinataire est obligatoire")
        @Size(max = 100)
        String recipientName,

        @NotBlank(message = "L'adresse de ramassage est obligatoire")
        @Size(max = 255)
        String pickupAddress,

        @NotBlank(message = "L'adresse de livraison est obligatoire")
        @Size(max = 255)
        String deliveryAddress,

        @Size(max = 500)
        String packageDescription
) {
}