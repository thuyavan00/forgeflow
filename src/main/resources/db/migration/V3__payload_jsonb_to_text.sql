ALTER TABLE jobs
ALTER COLUMN payload TYPE TEXT
  USING payload::text;
