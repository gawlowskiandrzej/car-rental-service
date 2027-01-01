package org.cr.gateway.service;

import lombok.RequiredArgsConstructor;
import org.cr.gateway.model.CarType;
import org.cr.gateway.model.RabbitConfig;
import org.cr.gateway.model.RentalMapper;
import org.cr.gateway.model.RentalStatus;
import org.cr.gateway.model.dto.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CarRentalService {
    private final RabbitTemplate rabbitTemplate;
    private final RentalMapper mapper;
    private final WebClient webClient;
    private final Map<UUID, ArrayList<RentalResponse>> statuses = new ConcurrentHashMap<>();

    public UUID sendRequest(RentalInput input, Long carId){
        UUID uuid = UUID.randomUUID();
        final RentalRequest rentalRequest = mapper.toRequest(
                input,
                uuid,
                carId,
                CarType.ECONOMY
        );
        rabbitTemplate.convertAndSend(RabbitConfig.TOPIC, RabbitConfig.REQUEST_QUEUE, rentalRequest);
        return uuid;
    }

    public RentalStatusResponse getRentalStatus(UUID uuid) {
        ArrayList<RentalResponse> rentalStatuses = statuses.get(uuid);

        if (rentalStatuses == null || rentalStatuses.size() < 2) {
            return new RentalStatusResponse(
                    uuid,
                    RentalStatus.PENDING
            );
        }

        List<RentalResponse> cancelled = rentalStatuses.stream()
                .filter(r -> r.getStatus() == InsuranceStatus.CANCELLED)
                .toList();

        if (!cancelled.isEmpty()) {
            String message = cancelled.stream()
                    .filter(RentalFailResponse.class::isInstance)
                    .map(RentalFailResponse.class::cast)
                    .map(RentalFailResponse::getMessage)
                    .collect(Collectors.joining(", "));

            return new RentalStatusResponse(
                    uuid,
                    RentalStatus.CANCELLED,
                    message.isBlank() ? null : message
            );
        }

        boolean allConfirmed = rentalStatuses.stream()
                .allMatch(r -> r.getStatus() == InsuranceStatus.CONFIRMED);

        if (allConfirmed) {
            return new RentalStatusResponse(
                    uuid,
                    RentalStatus.CONFIRMED
            );
        }

        return new RentalStatusResponse(
                uuid,
                RentalStatus.PENDING
        );
    }
    public RentalAggregateResponse getResult(UUID uuid){
        // TODO: przeliczanie finalnej ceny za obie rzeczy z serwisów

        return getAggregateResponse(uuid);
    }
    private RentalAggregateResponse getAggregateResponse(UUID uuid) {

        ArrayList<RentalResponse> rentalStatuses = statuses.get(uuid);

        if (rentalStatuses == null) {
            return null;
        }

        RentalAggregateResponse aggregate = new RentalAggregateResponse();

        for (RentalResponse response : rentalStatuses) {

            if (response instanceof PolicyResponse policyResponse) {
                aggregate.setPolicyResponse(policyResponse);
            }

            if (response instanceof CarResponse carResponse) {
                aggregate.setCarResponse(carResponse);
            }
        }

        return aggregate;
    }

    public void receiveResponse(RentalResponse response){
        final UUID key = UUID.fromString(response.getExternalReference());
        statuses.computeIfAbsent(key, e -> new ArrayList<>())
                .add(response);
    }

    public List<CarApiResponse> getCars() {
        return webClient.get()
                .uri("/api/cars")
                .retrieve()
                .bodyToFlux(CarApiResponse.class)
                .collectList()
                .block();
    }
}
