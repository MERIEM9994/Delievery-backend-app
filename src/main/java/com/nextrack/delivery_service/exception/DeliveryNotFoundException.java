package com.nextrack.delivery_service.exception;

public class DeliveryNotFoundException extends RuntimeException {
    public DeliveryNotFoundException(Long id) {
        super("Livraison introuvable avec l'id " + id);
    }
}