CREATE TABLE IF NOT EXISTS customers (
                                         id BIGSERIAL PRIMARY KEY,
                                         name TEXT NOT NULL,
                                         surname TEXT NOT NULL,
                                         age INTEGER,
                                         phone_number TEXT,
                                         city TEXT
);