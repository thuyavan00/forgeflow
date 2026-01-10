package com.thuyavan.forgeflow.jobs;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "job_attempts")
@Getter
@Setter
public class JobAttempt {

    @Id
    private UUID id;

    @Column(name = "job_id", nullable = false)
    private UUID jobId;

    @Column(name = "attempt_no", nullable = false)
    private int attemptNo;

    @Column(name = "worker_id")
    private String workerId;

    @Column(name = "leased_at", nullable = false)
    private Instant leasedAt;

    @Column(name = "started_at")
    private Instant startedAt;

    @Column(name = "finished_at")
    private Instant finishedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private JobAttemptStatus status;

    @Column(name = "result")
    private String result;

    @Column(name = "error")
    private String error;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @PrePersist
    void prePersist() {
        if (id == null) id = UUID.randomUUID();
        if (leasedAt == null) leasedAt = Instant.now();
        if (createdAt == null) createdAt = Instant.now();
    }
}
