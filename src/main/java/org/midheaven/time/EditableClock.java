package org.midheaven.time;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class EditableClock extends Clock {
    
    private final ZoneId zoneId;
    private Instant instant;
    
    EditableClock(Instant instant, ZoneId zoneId) {
        this.instant = instant;
        this.zoneId = zoneId;
    }
    
    @Override
    public ZoneId getZone() {
        return zoneId;
    }
    
    @Override
    public Clock withZone(ZoneId zone) {
        return new EditableClock(
            ZonedDateTime.ofInstant(this.instant, this.zoneId)
                .withZoneSameInstant(zone)
                .toInstant()
            , zone
        );
    }
    
    @Override
    public Instant instant() {
        return instant;
    }
    
    public void set(LocalDateTime dateTime) {
        this.instant = dateTime.atZone(this.zoneId).toInstant();
    }
    
    public void advanceBy(Duration duration) {
        this.instant = this.instant.plus(duration);
    }
    
}
