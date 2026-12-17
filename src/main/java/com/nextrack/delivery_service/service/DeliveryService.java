package com.nextrack.delivery_service.service;

import com.nextrack.delivery_service.dto.DeliveryRequest;
import com.nextrack.delivery_service.dto.DeliveryResponse;
import com.nextrack.delivery_service.exception.DeliveryNotFoundException;
import com.nextrack.delivery_service.exception.InvalidDeliveryStateException;
import com.nextrack.delivery_service.model.Delivery;
import com.nextrack.delivery_service.model.DeliveryStatus;
import com.nextrack.delivery_service.repository.DeliveryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    @Transactional
    public DeliveryResponse create(DeliveryRequest request) {
        Delivery delivery = new Delivery();
        applyRequest(delivery, request);
        Delivery saved = deliveryRepository.save(delivery);
        return DeliveryResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<DeliveryResponse> findAll() {
        return deliveryRepository.findAll().stream()
                .map(DeliveryResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public DeliveryResponse findById(Long id) {
        return DeliveryResponse.from(getOrThrow(id));
    }

    @Transactional
    public DeliveryResponse update(Long id, DeliveryRequest request) {
        Delivery delivery = getOrThrow(id);
        if (delivery.getStatus() != DeliveryStatus.CREATED) {
            throw new InvalidDeliveryStateException(
                    "Seule une livraison au statut CREATED peut être modifiée");
        }
        applyRequest(delivery, request);
        return DeliveryResponse.from(delivery);
    }

    @Transactional
    public DeliveryResponse cancel(Long id) {
        Delivery delivery = getOrThrow(id);
        if (delivery.getStatus() != DeliveryStatus.CREATED) {
            throw new InvalidDeliveryStateException(
                    "Seule une livraison au statut CREATED peut être annulée");
        }
        delivery.setStatus(DeliveryStatus.CANCELLED);
        return DeliveryResponse.from(delivery);
    }

    private Delivery getOrThrow(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new DeliveryNotFoundException(id));
    }

    private void applyRequest(Delivery delivery, DeliveryRequest request) {
        delivery.setSenderName(request.senderName());
        delivery.setRecipientName(request.recipientName());
        delivery.setPickupAddress(request.pickupAddress());
        delivery.setDeliveryAddress(request.deliveryAddress());
        delivery.setPackageDescription(request.packageDescription());
    }
}