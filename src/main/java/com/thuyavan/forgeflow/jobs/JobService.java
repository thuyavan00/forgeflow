package com.thuyavan.forgeflow.jobs;

import com.thuyavan.forgeflow.jobs.api.CreateJobRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository repo;
    private final JobAttemptRepository attempts;


    @Transactional
    public Job create(CreateJobRequest req) {
        String idem = (req.getIdempotencyKey() == null || req.getIdempotencyKey().isBlank())
                ? null : req.getIdempotencyKey();

        if (idem != null) {
            var existing = repo.findByTenantIdAndIdempotencyKey(req.getTenantId(), idem);
            if (existing.isPresent()) return existing.get();
        }

        Job job = new Job();
        job.setTenantId(req.getTenantId());
        job.setQueue(req.getQueue());
        job.setType(req.getType());
        job.setPayload(req.getPayload());
        job.setPriority(req.getPriority());
        job.setMaxAttempts(req.getMaxAttempts());
        job.setIdempotencyKey(idem);
        job.setStatus(JobStatus.PENDING);

        return repo.save(job);
    }

    @Transactional(readOnly = true)
    public Job get(UUID id) {
        return repo.findById(id).orElseThrow(() -> new JobNotFoundException(id));
    }

    @Transactional
    public Job cancel(UUID id) {
        Job job = get(id);
        JobTransitions.assertAllowed(job.getStatus(), JobStatus.CANCELLED);
        job.setStatus(JobStatus.CANCELLED);
        return repo.save(job);
    }

    @Transactional(readOnly = true)
    public java.util.List<JobAttempt> getAttempts(UUID jobId) {
        get(jobId);
        return attempts.findByJobIdOrderByAttemptNoAsc(jobId);
    }

}
