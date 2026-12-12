package upc.edu.pe.eb7800u202516291.irrigation.domain.model.events;

import upc.edu.pe.eb7800u202516291.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public record SupplyOrderCreatedEvent (
        Long stationId,
        Long orderId,
        WaterVolume requestedVolume,
        LocalDateTime requestedAt
){

}
