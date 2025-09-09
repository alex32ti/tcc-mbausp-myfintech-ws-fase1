CREATE TABLE credit_process_comment (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    assistence_id BIGINT,
    credit_request_id BIGINT,
    stage ENUM('ASSISTENCE', 'ASSESSMENT', 'MANAGEMENT') NOT NULL,
    comment TEXT NOT NULL,
    previous_status VARCHAR(50),
    actual_status VARCHAR(50),
    created_at DATETIME NOT NULL,
    
    CONSTRAINT fk_credit_process_comment_assistence 
        FOREIGN KEY (assistence_id) REFERENCES assistence(id),
    CONSTRAINT fk_credit_process_comment_credit_request 
        FOREIGN KEY (credit_request_id) REFERENCES credit_request(id),
    
    INDEX idx_credit_process_comment_assistence_id (assistence_id),
    INDEX idx_credit_process_comment_credit_request_id (credit_request_id),
    INDEX idx_credit_process_comment_created_at (created_at),
    INDEX idx_credit_process_comment_stage (stage)
);
