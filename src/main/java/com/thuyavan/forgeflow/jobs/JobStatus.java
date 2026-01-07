package com.thuyavan.forgeflow.jobs;

public enum JobStatus {
    PENDING,
    RUNNING,
    SUCCEEDED,
    FAILED,
    RETRY_SCHEDULED,
    DEAD,
    CANCELLED
}
