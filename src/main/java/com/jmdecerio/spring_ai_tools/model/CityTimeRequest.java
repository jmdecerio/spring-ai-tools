package com.jmdecerio.spring_ai_tools.model;


import org.springframework.context.annotation.Description;

@Description("Request the current time, providing zone id for the cityZoneId")
public record CityTimeRequest(String cityZoneId) {
}
