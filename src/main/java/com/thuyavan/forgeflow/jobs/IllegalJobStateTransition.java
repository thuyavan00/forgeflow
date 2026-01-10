package com.thuyavan.forgeflow.jobs;

public class IllegalJobStateTransition extends RuntimeException {
    public IllegalJobStateTransition(JobStatus from, JobStatus to) {
        super("Illegal job state transition: " + from + " -> " + to);
    }
}
