DROP DATABASE IF EXISTS pokecenter;
CREATE DATABASE pokecenter;
USE pokecenter;
-- Aqui van las clases madres con sus atributos

create table Entrenador
(
id_entrenador INT AUTO_INCREMENT PRIMARY KEY,
nombre varchar (25) not null,
region varchar (25) not null,
telefono varchar (9) not null
);

create table Pokemon(
codigoIngreso varchar(6) PRIMARY KEY,
nombre varchar (25) not null,
tipo VARCHAR(25) NOT NULL,
naturaleza VARCHAR(50) NOT NULL,
peso DOUBLE NOT NULL,
altura DOUBLE NOT NULL,
salud_actual INT (3) NOT NULL,
estado VARCHAR(20) NOT NULL DEFAULT 'Ingresado',
hidratacion INT (3),
envenenado BOOLEAN,
dureza INT,
enterrado BOOLEAN,
transparencia INT (3),
maldicion BOOLEAN,
id_entrenador INT NOT NULL,
FOREIGN KEY (id_entrenador) REFERENCES entrenador(id_entrenador)
);

