CREATE TABLE job_attempts (
                              id UUID PRIMARY KEY,
                              job_id UUID NOT NULL REFERENCES jobs(id) ON DELETE CASCADE,
                              attempt_no INT NOT NULL,

                              worker_id TEXT NULL,

                              leased_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                              started_at TIMESTAMPTZ NULL,
                              finished_at TIMESTAMPTZ NULL,

                              status TEXT NOT NULL, -- RUNNING, SUCCEEDED, FAILED
                              result TEXT NULL,
                              error TEXT NULL,

                              created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE UNIQUE INDEX ux_job_attempts_job_attempt
    ON job_attempts (job_id, attempt_no);

CREATE INDEX ix_job_attempts_job
    ON job_attempts (job_id);
