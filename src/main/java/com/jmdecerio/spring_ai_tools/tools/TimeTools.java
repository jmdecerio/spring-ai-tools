package com.jmdecerio.spring_ai_tools.tools;

import com.jmdecerio.spring_ai_tools.model.CityTimeRequest;
import com.jmdecerio.spring_ai_tools.model.CityTimeResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.function.Function;

@Slf4j
@Component
public class TimeTools implements Function<CityTimeRequest, CityTimeResponse> {

    @Override
    public CityTimeResponse apply(CityTimeRequest cityZoneId) {
        log.info("Getting the current time in {}", cityZoneId.cityZoneId());
        var now = LocalDateTime.now(ZoneId.of(cityZoneId.cityZoneId()));
        return new CityTimeResponse(now.toString());
    }
}
