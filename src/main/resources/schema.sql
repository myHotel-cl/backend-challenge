CREATE TABLE hotels (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE guests (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
);

CREATE TABLE surveys (
    id BIGINT PRIMARY KEY,
    hotel_id BIGINT NOT NULL,
    guest_id BIGINT NOT NULL,
    score DOUBLE NOT NULL,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_survey_hotel FOREIGN KEY (hotel_id) REFERENCES hotels(id),
    CONSTRAINT fk_survey_guest FOREIGN KEY (guest_id) REFERENCES guests(id)
);

CREATE TABLE emails (
   id BIGINT PRIMARY KEY AUTO_INCREMENT,
   sender VARCHAR(255) NOT NULL,
   recipient VARCHAR(255) NOT NULL,
   subject VARCHAR(255),
   body TEXT
);