package com.thuyavan.forgeflow.jobs.api;

import com.thuyavan.forgeflow.jobs.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/v1/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobResponse create(@Valid @RequestBody CreateJobRequest req) {
        return JobResponse.from(service.create(req));
    }

    @GetMapping("/{id}")
    public JobResponse get(@PathVariable UUID id) {
        return JobResponse.from(service.get(id));
    }

    @PostMapping("/{id}/cancel")
    public JobResponse cancel(@PathVariable UUID id) {
        return JobResponse.from(service.cancel(id));
    }
    
    @GetMapping("/{id}/attempts")
    public java.util.List<JobAttemptResponse> attempts(@PathVariable UUID id) {
        return service.getAttempts(id).stream().map(JobAttemptResponse::from).toList();
    }

}
