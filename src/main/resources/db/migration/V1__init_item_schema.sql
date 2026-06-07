CREATE TABLE IF NOT EXISTS items (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    description VARCHAR(500),
    type        VARCHAR(50) NOT NULL,
    price       BIGINT NOT NULL DEFAULT 0,
    rarity      VARCHAR(50) NOT NULL DEFAULT 'COMMON',
    image_url   VARCHAR(500),
    is_available BOOLEAN NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS user_items (
    id          BIGSERIAL PRIMARY KEY,
    user_id     VARCHAR(255) NOT NULL,
    item_id     BIGINT NOT NULL REFERENCES items(id),
    is_equipped BOOLEAN NOT NULL DEFAULT FALSE,
    acquired_at TIMESTAMP NOT NULL DEFAULT NOW(),
    UNIQUE(user_id, item_id)
);

CREATE INDEX IF NOT EXISTS idx_user_items_user_id ON user_items(user_id);

CREATE TABLE IF NOT EXISTS loot_boxes (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    description VARCHAR(500),
    price       BIGINT NOT NULL,
    is_available BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS loot_box_items (
    loot_box_id BIGINT NOT NULL REFERENCES loot_boxes(id),
    item_id     BIGINT NOT NULL REFERENCES items(id),
    weight      INTEGER NOT NULL DEFAULT 1,
    PRIMARY KEY (loot_box_id, item_id)
);
