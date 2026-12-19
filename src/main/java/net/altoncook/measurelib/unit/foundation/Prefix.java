package net.altoncook.measurelib.unit.foundation;

import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public record Prefix(String name, String symbol, double scaleFactor) {

    public <U extends Unit<U>> U applyTo(U unit, UnitFactory<U> factory) {
        return factory.create(
                this.name + unit.name,
                this.name + unit.nameSingle,
                this.symbol + unit.symbol,
                UnitConverter.linear(unit.toBaseDelta(1.0) * scaleFactor)
        );
    }

    @FunctionalInterface
    public interface UnitFactory<U extends Unit<U>> {
        U create(String name, String nameSingle, String symbol, UnitConverter scaleFactor);
    }
}
