package upc.edu.pe.eb7800u202516291.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Set;

/**
 * Immutable Value Object representing a water volume with amount and measurement unit.
 *
 * @param amount water volume amount (non-negative, up to 2 decimal places, representable in DECIMAL(15,2))
 * @param unit   measurement unit ({@code M3} or {@code L})
 * @author David Meza Tataje
 */

public record WaterVolume(BigDecimal amount, String unit) {

    private static final Set<String> VALID_UNITS = Set.of("M3", "L");
    private static final BigDecimal MAX_DECIMAL_15_2 = new BigDecimal("9999999999999.99");


    public WaterVolume {
        if (amount == null) {
            throw new IllegalArgumentException("Water volume amount must not be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Water volume amount must not be negative");
        }
        BigDecimal normalized = amount.stripTrailingZeros();
        if (normalized.compareTo(BigDecimal.ZERO) != 0 && normalized.scale() > 2) {
            throw new IllegalArgumentException("Water volume amount must have at most two decimal places");
        }
        if (amount.compareTo(MAX_DECIMAL_15_2) > 0) {
            throw new IllegalArgumentException("Water volume amount exceeds DECIMAL(15,2) capacity");
        }
        if (unit == null || !VALID_UNITS.contains(unit)) {
            throw new IllegalArgumentException("Water volume unit must be M3 or L");
        }
    }



    public WaterVolume subtract(WaterVolume other) {
        if (other == null) {
            throw new IllegalArgumentException("Volume to subtract must not be null");
        }
        if (!this.unit.equals(other.unit)) {
            throw new IllegalArgumentException("Cannot subtract volumes with different units");
        }
        BigDecimal remaining = this.amount.subtract(other.amount);
        if (remaining.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Resulting water volume cannot be negative");
        }
        return new WaterVolume(remaining, this.unit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WaterVolume that)) return false;
        return Objects.equals(unit, that.unit)
                && amount != null
                && that.amount != null
                && amount.compareTo(that.amount) == 0;
    }

    @Override
    public int hashCode() {
        BigDecimal normalized = (amount == null)
                ? null
                : (amount.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : amount.stripTrailingZeros());
        return Objects.hash(normalized, unit);
    }

}