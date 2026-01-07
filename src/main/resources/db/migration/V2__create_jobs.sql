CREATE TABLE jobs (
    id UUID PRIMARY KEY,
    tenant_id TEXT NOT NULL,
    queue TEXT NOT NULL,
    type TEXT NOT NULL,
    payload JSONB NOT NULL,
    status TEXT NOT NULL,
    priority INT NOT NULL DEFAULT 0,

    run_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    next_run_at TIMESTAMPTZ NULL,

    attempt INT NOT NULL DEFAULT 0,
    max_attempts INT NOT NULL DEFAULT 3,

    idempotency_key TEXT NULL,

    lease_owner TEXT NULL,
    lease_expires_at TIMESTAMPTZ NULL,

    last_error TEXT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE UNIQUE INDEX ux_jobs_tenant_idempotency
    ON jobs (tenant_id, idempotency_key)
    WHERE idempotency_key IS NOT NULL;

CREATE INDEX ix_jobs_lease_expiry
    ON jobs (lease_expires_at);

CREATE INDEX ix_jobs_queue_status_time
    ON jobs (tenant_id, queue, status, next_run_at, priority DESC, run_at);
