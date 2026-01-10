package com.thuyavan.forgeflow.jobs;

import java.util.EnumSet;
import java.util.Map;

public final class JobTransitions {

    private static final Map<JobStatus, EnumSet<JobStatus>> ALLOWED = Map.of(
            JobStatus.PENDING, EnumSet.of(JobStatus.RUNNING, JobStatus.CANCELLED),
            JobStatus.RUNNING, EnumSet.of(JobStatus.SUCCEEDED, JobStatus.FAILED, JobStatus.RETRY_SCHEDULED, JobStatus.DEAD),
            JobStatus.FAILED, EnumSet.of(JobStatus.RETRY_SCHEDULED, JobStatus.DEAD),
            JobStatus.RETRY_SCHEDULED, EnumSet.of(JobStatus.RUNNING, JobStatus.CANCELLED, JobStatus.PENDING),
            JobStatus.SUCCEEDED, EnumSet.noneOf(JobStatus.class),
            JobStatus.DEAD, EnumSet.noneOf(JobStatus.class),
            JobStatus.CANCELLED, EnumSet.noneOf(JobStatus.class)
    );

    private JobTransitions() {}

    public static void assertAllowed(JobStatus from, JobStatus to) {
        var allowed = ALLOWED.getOrDefault(from, EnumSet.noneOf(JobStatus.class));
        if (!allowed.contains(to)) {
            throw new IllegalJobStateTransition(from, to);
        }
    }
}
