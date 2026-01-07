package com.thuyavan.forgeflow.jobs.api;

import com.thuyavan.forgeflow.jobs.Job;
import com.thuyavan.forgeflow.jobs.JobStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
public class JobResponse {
    private UUID id;
    private String tenantId;
    private String queue;
    private String type;
    private JobStatus status;
    private int priority;
    private int attempt;
    private int maxAttempts;
    private Instant runAt;
    private Instant createdAt;

    public static JobResponse from(Job j) {
        return JobResponse.builder()
                .id(j.getId())
                .tenantId(j.getTenantId())
                .queue(j.getQueue())
                .type(j.getType())
                .status(j.getStatus())
                .priority(j.getPriority())
                .attempt(j.getAttempt())
                .maxAttempts(j.getMaxAttempts())
                .runAt(j.getRunAt())
                .createdAt(j.getCreatedAt())
                .build();
    }
}
