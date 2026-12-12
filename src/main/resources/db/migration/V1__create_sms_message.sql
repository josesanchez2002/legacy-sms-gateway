-- One row per outbound SMS. Status moves QUEUED -> SENT -> DELIVERED, or to FAILED.
CREATE TABLE sms_message (
    id              UUID         PRIMARY KEY,
    to_number       VARCHAR(20)  NOT NULL,
    body            VARCHAR(1600) NOT NULL,
    status          VARCHAR(20)  NOT NULL,
    carrier_ref     VARCHAR(100),
    failure_reason  VARCHAR(500),
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now(),
    updated_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now(),
    CONSTRAINT chk_sms_message_status
        CHECK (status IN ('QUEUED', 'SENT', 'DELIVERED', 'FAILED'))
);

CREATE INDEX idx_sms_message_status ON sms_message (status);
