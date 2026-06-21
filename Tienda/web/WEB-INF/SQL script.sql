CREATE DATABASE Tiendaofi;

CREATE TABLE Productos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100),
    precio DOUBLE,
    stock INT
);

INSERT INTO Productos (nombre, precio, stock) VALUES
('Arroz', '1500', '36'),
('Frijoles', '800', '90');

CREATE TABLE TiposProducto (
id int AUTO_INCREMENT PRIMARY KEY,
categoria varchar(100) NOT NULL);

