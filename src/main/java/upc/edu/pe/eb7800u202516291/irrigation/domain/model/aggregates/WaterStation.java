package upc.edu.pe.eb7800u202516291.irrigation.domain.model.aggregates;

import lombok.Getter;
import upc.edu.pe.eb7800u202516291.irrigation.domain.exceptions.IncompatibleVolumeUnitException;
import upc.edu.pe.eb7800u202516291.irrigation.domain.exceptions.InsufficientWaterVolumeException;
import upc.edu.pe.eb7800u202516291.irrigation.domain.exceptions.WaterStationUnavailableException;
import upc.edu.pe.eb7800u202516291.irrigation.domain.model.valueobjects.StationStatus;
import upc.edu.pe.eb7800u202516291.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import upc.edu.pe.eb7800u202516291.shared.domain.model.valueobjects.WaterVolume;

import java.math.BigDecimal;
import java.util.regex.Pattern;

@Getter
public class WaterStation  extends AbstractDomainAggregateRoot{
    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("^AF-\\d{6}$");

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;


    public WaterStation(String stationCode, String locationCode, WaterVolume availableVolume){
        this(null, stationCode, locationCode,availableVolume, null);
    }

    public WaterStation(
            Long id,
            String stationCode,
            String locationCode,
            WaterVolume availableVolume,
            Long activeOrderId){
        validateInvariants(stationCode, locationCode,availableVolume);
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
    }

    private void validateInvariants(String stationCode, String locationCode, WaterVolume availableVolume){
        if(stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()){
            throw  new IllegalArgumentException("Station code must  follow format AF-XXXXXX");
        }
        if(locationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()){
            throw  new IllegalArgumentException("Location code must not be null or blank");
        }
        if(availableVolume == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()){
            throw  new IllegalArgumentException("Available volume must no be null");
        }
    }

    public StationStatus getStationStatus() {
        if (availableVolume.amount().compareTo(BigDecimal.ZERO) > 0 && activeOrderId == null) {
            return StationStatus.UNAVILABLE;
        }

    }

    public  void  validateSupplyrequest(WaterVolume requested){
        if (requested == null) throw  new IllegalArgumentException("Requseted volume is required");
        if(!isEligibleForSupply()){
            throw new WaterStationUnavailableException("Water Station" + requestedVolume.unit() + "does not match station unit" + this.availableVolume.unit());
        }
        if(!this.availableVolume.unit().equals(requestedVolume.unit())){
            throw new IncompatibleVolumeUnitException("Requested Volume Unit" + stationCode + "is currently unaivavle");
        }
        if (this.availableVolume.amount().compareTo(requestedVolume.amount() < 0)){
            throw new InsufficientWaterVolumeException("Requested Volume excceds available" + stationCode);

        }

    }

    public  void reserveSupply(Long orderId, WaterVolume requestedVolume){
        if (orderId == null || orderId <=0){
            throw new IllegalArgumentException("Active order id must be a positive");

        }

        validateSupplyrequest(requestedVolume);
        this.availableVolume = this.availableVolume.subtract(requestedVolume);
        this.activeOrderId = orderId;
    }
}
