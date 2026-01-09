CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(150) NOT NULL UNIQUE,
                       role VARCHAR(30) NOT NULL,
                       created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE service_item (
                              id BIGSERIAL PRIMARY KEY,
                              name VARCHAR(100) NOT NULL,
                              duration_minutes INT NOT NULL,
                              price_cents INT NOT NULL,
                              active BOOLEAN NOT NULL DEFAULT true
);

CREATE TABLE barber_profile (
                                id BIGSERIAL PRIMARY KEY,
                                user_id BIGINT NOT NULL,
                                active BOOLEAN NOT NULL DEFAULT true,
                                CONSTRAINT fk_barber_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE appointment (
                             id BIGSERIAL PRIMARY KEY,
                             barber_id BIGINT NOT NULL,
                             customer_id BIGINT NOT NULL,
                             service_id BIGINT NOT NULL,
                             start_at TIMESTAMP NOT NULL,
                             end_at TIMESTAMP NOT NULL,
                             status VARCHAR(30) NOT NULL,
                             created_at TIMESTAMP NOT NULL DEFAULT now(),

                             CONSTRAINT fk_appointment_barber FOREIGN KEY (barber_id) REFERENCES barber_profile(id),
                             CONSTRAINT fk_appointment_customer FOREIGN KEY (customer_id) REFERENCES users(id),
                             CONSTRAINT fk_appointment_service FOREIGN KEY (service_id) REFERENCES service_item(id)
);

