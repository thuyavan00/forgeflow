package com.thuyavan.forgeflow.jobs;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JobRepository extends JpaRepository<Job, UUID> {
    Optional<Job> findByTenantIdAndIdempotencyKey(String tenantId, String idempotencyKey);
}
