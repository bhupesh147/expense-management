-- =====================================================
-- ROLES
-- =====================================================

CREATE TABLE IF NOT EXISTS roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255)
);

-- =====================================================
-- USERS
-- =====================================================

CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
);

-- =====================================================
-- USER ROLES
-- =====================================================

CREATE TABLE IF NOT EXISTS user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,

    PRIMARY KEY (user_id, role_id),

    CONSTRAINT fk_user_roles_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_user_roles_role
        FOREIGN KEY (role_id)
        REFERENCES roles(id)
        ON DELETE CASCADE
);

-- =====================================================
-- CATEGORIES
-- =====================================================

CREATE TABLE IF NOT EXISTS categories (

    id BIGSERIAL PRIMARY KEY,

    name VARCHAR(100) NOT NULL UNIQUE,

    description VARCHAR(255)

);

-- =====================================================
-- EXPENSES
-- =====================================================
CREATE TABLE IF NOT EXISTS expenses (

    id BIGSERIAL PRIMARY KEY,

    title VARCHAR(100) NOT NULL,

    amount NUMERIC(12,2) NOT NULL,

    description VARCHAR(500),

    expense_date DATE NOT NULL,

    payment_method VARCHAR(30) NOT NULL,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    user_id BIGINT NOT NULL,

    category_id BIGINT NOT NULL,

    CONSTRAINT fk_expense_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_expense_category
        FOREIGN KEY (category_id)
        REFERENCES categories(id)
);
-- =====================================================
-- DEFAULT ROLES
-- =====================================================

INSERT INTO roles(name, description)
VALUES
('ADMIN','Administrator role'),
('USER','Default user role')
ON CONFLICT(name) DO NOTHING;

-- =====================================================
-- DEFAULT CATEGORIES
-- =====================================================

INSERT INTO categories(name, description)
VALUES
('Food','Food & Dining'),
('Travel','Travel Expenses'),
('Shopping','Shopping'),
('Bills','Utility Bills'),
('Entertainment','Movies, Games, OTT'),
('Medical','Healthcare'),
('Education','Books & Courses'),
('Fuel','Fuel & Transport'),
('Salary','Income'),
('Others','Miscellaneous')
ON CONFLICT(name) DO NOTHING;



---add on changes

ALTER TABLE expense
ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'PENDING',

ADD COLUMN rejection_reason VARCHAR(500),

ADD COLUMN submitted_at TIMESTAMP,

ADD COLUMN approved_at TIMESTAMP,

ADD COLUMN rejected_at TIMESTAMP,

ADD COLUMN approved_by BIGINT;

ALTER TABLE expense
ADD CONSTRAINT fk_expense_approved_by
FOREIGN KEY (approved_by)
REFERENCES users(id);

UPDATE expense
SET
    status = 'PENDING',
    submitted_at = CURRENT_TIMESTAMP
WHERE status IS NULL;


ALTER TABLE users
ADD COLUMN created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
ADD COLUMN updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE categories
ADD COLUMN icon VARCHAR(50) NOT NULL DEFAULT 'folder';

