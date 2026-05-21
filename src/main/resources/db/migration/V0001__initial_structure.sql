
CREATE SCHEMA IF NOT EXISTS auth;

CREATE TABLE auth.users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    uuid UUID DEFAULT gen_random_uuid()
);
ALTER TABLE auth.users ADD CONSTRAINT users_uuid_unique UNIQUE (uuid);

CREATE TABLE auth.roles (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE auth.user_roles (
    user_id BIGINT NOT NULL REFERENCES auth.users(id),
    role_id INT NOT NULL REFERENCES auth.roles(id),
    PRIMARY KEY (user_id, role_id)
);

INSERT INTO auth.roles (name) VALUES ('buyer'), ('seller'), ('admin');

CREATE SCHEMA IF NOT EXISTS marketplace;

CREATE TABLE marketplace.services (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price NUMERIC(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT now()
);

CREATE TABLE marketplace.orders (
    id BIGSERIAL PRIMARY KEY,
    buyer_uuid UUID NOT NULL REFERENCES auth.users(uuid),
    seller_uuid UUID NOT NULL REFERENCES auth.users(uuid),
    service_id BIGINT NOT NULL REFERENCES marketplace.services(id),
    status VARCHAR(20) DEFAULT 'pending',
    total_price NUMERIC(10,2),
    created_at TIMESTAMP DEFAULT now()
);