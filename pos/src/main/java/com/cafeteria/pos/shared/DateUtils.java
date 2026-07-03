package com.cafeteria.pos.shared;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

@Component
public class DateUtils {


    public static LocalDateTime toLocalTime(
            Instant utcDateTime
    ) {
        return utcDateTime
                .atZone(ZoneOffset.UTC)
                .withZoneSameInstant(
                        ZoneId.of("America/Santo_Domingo")
                )
                .toLocalDateTime();
    }
}
