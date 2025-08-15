CREATE TABLE url_mapping (
    id BIGSERIAL PRIMARY KEY NOT NULL,
    long_url VARCHAR NOT NULL,
    short_url VARCHAR UNIQUE NOT NULL,
    url_name VARCHAR NOT NULL,
    description VARCHAR NOT NULL,
    created_at DATE NOT NULL,
    updated_at DATE
);