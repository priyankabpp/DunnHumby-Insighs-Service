package com.example.campaignclicks.api;
import java.time.Instant;
public record ClickMetricResponse(String campaignId, String metric, long count, String unit,
 Instant from, Instant to, String requestId) {}