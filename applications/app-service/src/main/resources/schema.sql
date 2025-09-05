CREATE TABLE `autenticacion`.`user` (
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
	identification BIGINT NOT NULL UNIQUE,
    name TEXT NOT NULL,
    lastname TEXT NOT NULL,
    birthdate TEXT,
    address TEXT,
    phone INT,
    mail VARCHAR(200) NOT NULL UNIQUE,
    salary DECIMAL(10,2) NOT NULL
);