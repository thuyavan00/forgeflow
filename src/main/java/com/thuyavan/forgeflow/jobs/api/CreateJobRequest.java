package com.thuyavan.forgeflow.jobs.api;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateJobRequest {

    @NotBlank
    private String tenantId;

    @NotBlank
    private String queue;

    @NotBlank
    private String type;

    @NotBlank
    private String payload;

    @Min(0)
    private int priority = 0;

    @Min(1) @Max(100)
    private int maxAttempts = 3;

    private String idempotencyKey;
}
