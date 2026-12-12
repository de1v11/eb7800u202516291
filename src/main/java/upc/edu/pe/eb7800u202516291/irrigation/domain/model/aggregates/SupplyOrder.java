package upc.edu.pe.eb7800u202516291.irrigation.domain.model.aggregates;

import lombok.Getter;
import upc.edu.pe.eb7800u202516291.irrigation.domain.exceptions.IncompatibleVolumeUnitException;
import upc.edu.pe.eb7800u202516291.irrigation.domain.exceptions.InsufficientWaterVolumeException;
import upc.edu.pe.eb7800u202516291.irrigation.domain.exceptions.WaterStationUnavailableException;
import upc.edu.pe.eb7800u202516291.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import upc.edu.pe.eb7800u202516291.irrigation.domain.model.valueobjects.OrderStatus;
import upc.edu.pe.eb7800u202516291.irrigation.domain.model.valueobjects.StationStatus;
import upc.edu.pe.eb7800u202516291.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import upc.edu.pe.eb7800u202516291.shared.domain.model.valueobjects.WaterVolume;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;


@Getter
public class SupplyOrder extends AbstractDomainAggregateRoot {

    private static final Pattern FARM_CODE_PATTERN = Pattern.compile("^A-Z{3}\n{3}$");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private final Long id; private final Long stationId;
    private final String farmCode; private final WaterVolume requestedVolume;
    private final OrderStatus orderStatus; private final LocalDateTime requestedAt;



public SupplyOrder( Long id, Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt) { validateInvariants(stationId, farmCode, requestedVolume, orderStatus, requestedAt, false); this.id = id; this.stationId = stationId; this.farmCode = farmCode; this.requestedVolume = requestedVolume; this.orderStatus = orderStatus; this.requestedAt = requestedAt; }
    private void validateInvariants( Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt, boolean checkNotFuture) {
    if (stationId == null || stationId <= 0) {
        throw new IllegalArgumentException("Station id must be a positive number"); }
    if (farmCode == null || !FARM_CODE_PATTERN.matcher(farmCode).matches()) {
        throw new IllegalArgumentException("Farm code must consist of 3 uppercase letters followed by 3 digits"); }
    if (requestedVolume == null || requestedVolume.amount().compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException("Requested volume amount must be strictly greater than zero"); }
    if (orderStatus == null) {
        throw new IllegalArgumentException("Order status must not be null"); }
    if (requestedAt == null) {
        throw new IllegalArgumentException("Requested timestamp must not be null"); }
    if (checkNotFuture && requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
        throw new IllegalArgumentException("Requested timestamp must not be in the future"); } }

     public void registerCreatedEvent() { if (this.id == null) {
         throw new IllegalStateException("Cannot register SupplyOrderCreatedEvent before order id is generated"); }
         registerDomainEvent(new SupplyOrderCreatedEvent( this.stationId, this.id, this.requestedVolume, this.requestedAt)); }

    private void registerDomainEvent(SupplyOrderCreatedEvent supplyOrderCreatedEvent) {

    }
}
