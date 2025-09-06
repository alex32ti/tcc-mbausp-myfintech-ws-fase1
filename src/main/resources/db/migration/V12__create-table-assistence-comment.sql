CREATE TABLE credit_process_comment (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    assistence_id BIGINT,
    credit_request_id BIGINT,
    stage VARCHAR(20) NOT NULL,
    comment TEXT NOT NULL,
    previous_status VARCHAR(50),
    actual_status VARCHAR(50),
    created_at DATETIME NOT NULL,
    
    CONSTRAINT fk_credit_process_comment_assistence 
        FOREIGN KEY (assistence_id) REFERENCES assistence(id),
    CONSTRAINT fk_credit_process_comment_credit_request 
        FOREIGN KEY (credit_request_id) REFERENCES credit_request(id)
);

CREATE INDEX idx_credit_process_comment_assistence_id ON credit_process_comment(assistence_id);
CREATE INDEX idx_credit_process_comment_credit_request_id ON credit_process_comment(credit_request_id);
CREATE INDEX idx_credit_process_comment_created_at ON credit_process_comment(created_at);
CREATE INDEX idx_credit_process_comment_stage ON credit_process_comment(stage);
