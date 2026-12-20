CREATE TABLE station (
    name     VARCHAR(100) PRIMARY KEY,
    capacity INT NOT NULL
);

CREATE TABLE bike (
    id            VARCHAR(50) PRIMARY KEY,
    station_name  VARCHAR(100) NOT NULL REFERENCES station(name),
    battery_level INT
);