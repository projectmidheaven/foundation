package org.midheaven.time;

import org.midheaven.lang.NotNullable;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * Provides a settable {@link Clock}
 */
public class EditableClockProvider implements ClockProvider {
    
    /**
     * Creates a {@link EditableClockProvider} at a given instant
     * @param dateTime the starting instant as a ZonedDateTime
     * @return the resulting provider
     */
    public static @NotNullable EditableClockProvider newInstance(ZonedDateTime dateTime){
        return newInstance(dateTime.toInstant(), dateTime.getZone());
    }
    
    /**
     * Creates a {@link EditableClockProvider} at a given instant
     * @param dateTime the starting instant as a LocalDateTime in UTC
     * @return the resulting provider
     */
    public static @NotNullable EditableClockProvider newInstanceAtUtc(LocalDateTime dateTime){
        return newInstance(dateTime.atZone(ZoneId.of("UTC")));
    }
    
    /**
     * Creates a {@link EditableClockProvider} at a given instant in a given zoneId
     * @param dateTime the starting instant as a LocalDateTime ar the given zoneId
     * @param zoneId the reference {@code ZoneId}
     * @return the resulting provider
     */
    public static @NotNullable EditableClockProvider newInstance(LocalDateTime dateTime, ZoneId zoneId){
        return newInstance(dateTime.atZone(zoneId));
    }
    
    /**
     * Creates a {@link EditableClockProvider} at a given instant in a given zoneId
     * @param instant the starting instant
     * @param zoneId the reference {@code ZoneId}
     * @return the resulting provider
     */
    public static @NotNullable EditableClockProvider newInstance(Instant instant, ZoneId zoneId){
        return new EditableClockProvider(instant, zoneId);
    }
    
    private final ZoneId zoneId;
    private final Instant instant;
    
    private EditableClockProvider(Instant instant, ZoneId zoneId){
        this.zoneId = zoneId;
        this.instant = instant;
    }
    
    /**
     * {@inheritDoc}
     *
     */
    @Override
    public EditableClock clock() {
        return new EditableClock(instant, zoneId);
    }
}

