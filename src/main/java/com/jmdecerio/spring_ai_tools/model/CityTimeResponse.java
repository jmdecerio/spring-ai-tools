package com.jmdecerio.spring_ai_tools.model;

import org.springframework.context.annotation.Description;

@Description("Response with the time of the requested cityZoneId")
public record CityTimeResponse(String time) {
}
