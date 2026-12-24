package org.cr.gateway.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.cr.gateway.model.CarType;
import org.cr.gateway.model.RabbitConfig;
import org.cr.gateway.model.RentalMapper;
import org.cr.gateway.model.RentalStatus;
import org.cr.gateway.model.dto.RentalInput;
import org.cr.gateway.model.dto.RentalRequest;
import org.cr.gateway.model.dto.RentalResponse;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;


@RestController
@RequiredArgsConstructor
@Slf4j
public class CarRentalController {

    private final RabbitTemplate rabbitTemplate;
    private final RentalMapper mapper;
    private final Map<UUID, RentalStatus> status = new ConcurrentHashMap<>();
    private final Map<UUID, ArrayList<RentalStatus>> done = new ConcurrentHashMap<>();

    @PostMapping("/car/rental/{id}")
    public UUID rent(
            @PathVariable Long id,
            @RequestBody RentalInput request
    ) {
        UUID uuid = UUID.randomUUID();
        status.put(uuid, RentalStatus.PENDING);
        final RentalRequest rentalRequest = mapper.toRequest(
                request,
                uuid,
                id,
                CarType.ECONOMY
        );
        rabbitTemplate.convertAndSend(RabbitConfig.ISSUE_QUEUE, rentalRequest);
        return uuid;
    }

    @GetMapping("/car/rental/{id}")
    public RentalStatus checkStatus(
            @PathVariable UUID id
    ) {
        return status.getOrDefault(id, RentalStatus.UNKNOWN);
    }

    @RabbitListener(queues = RabbitConfig.RESULT_QUEUE)
    public synchronized void onReceive(RentalResponse response) {
        try {
            final UUID key = UUID.fromString(response.externalReference());
            if (response.status() == RentalStatus.CANCELLED) {
                status.put(
                        key,
                        RentalStatus.CANCELLED
                );
                return;
            } else if (response.status() == RentalStatus.CONFIRMED) {
                done.computeIfAbsent(key, e -> new ArrayList<>())
                        .add(response.status());
                return;
            }

            final boolean allDone = done.getOrDefault(key, new ArrayList<>())
                    .stream()
                    .filter(e -> e.equals(RentalStatus.CONFIRMED))
                    .count() == 2;
            if (allDone) {
                status.put(key, RentalStatus.DONE);
            }

        }catch (Exception e){
            log.info("Unexpected exception {}", e.getMessage());
        }

    }
}
