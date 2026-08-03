CREATE TABLE videos (
                        id SERIAL PRIMARY KEY,
                        nombre VARCHAR(255) NOT NULL,
                        precio REAL,
                        stock INTEGER,
                        categoria VARCHAR(100)
);