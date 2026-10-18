package com.cnncomparator.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public record ExperimentSummaryResponse(
        Long id,
        String model,
        String dataset,

        @JsonProperty("test_accuracy")
        double testAccuracy,

        // Instant, not LocalDateTime: serializes with a trailing "Z", so the browser converts it
        // to the viewer's time zone instead of reading a bare UTC timestamp as local time.
        @JsonProperty("created_at")
        Instant createdAt,

        String note
) {
    // Used by the JPQL constructor expression in ExperimentRepository; Experiment.createdAt is
    // stored as a UTC LocalDateTime.
    public ExperimentSummaryResponse(Long id, String model, String dataset, double testAccuracy,
                                     LocalDateTime createdAt, String note) {
        this(id, model, dataset, testAccuracy, createdAt != null ? createdAt.toInstant(ZoneOffset.UTC) : null, note);
    }
}
