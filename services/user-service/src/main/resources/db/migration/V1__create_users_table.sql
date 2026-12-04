CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    full_name VARCHAR(30) NOT NULL,
    email_id VARCHAR(255) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    password VARCHAR(255) NOT NULL,
    role varchar(20) NOT NULL,
    constraint chk_users_role CHECK (role in ('CUSTOMER', 'STATION_OWNER', 'ADMIN'))
);