package com.thuyavan.forgeflow.jobs.api;

import com.thuyavan.forgeflow.jobs.JobAttempt;
import com.thuyavan.forgeflow.jobs.JobAttemptStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
public class JobAttemptResponse {
    private UUID id;
    private int attemptNo;
    private String workerId;
    private JobAttemptStatus status;
    private Instant leasedAt;
    private Instant startedAt;
    private Instant finishedAt;
    private String error;

    public static JobAttemptResponse from(JobAttempt a) {
        return JobAttemptResponse.builder()
                .id(a.getId())
                .attemptNo(a.getAttemptNo())
                .workerId(a.getWorkerId())
                .status(a.getStatus())
                .leasedAt(a.getLeasedAt())
                .startedAt(a.getStartedAt())
                .finishedAt(a.getFinishedAt())
                .error(a.getError())
                .build();
    }
}
