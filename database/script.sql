-- =============================================
-- HACKATHON - PROYECTO BASE
-- SQL SERVER 2025
-- =============================================

-- CAMBIAR: Nombre de la base de datos
IF DB_ID('HackathonDB') IS NULL
    CREATE DATABASE HackathonDB;
GO

USE HackathonDB;
GO

-- =============================================
-- 1. TABLA MAESTRA: CATEGORIA
-- CAMBIAR: Nombre y campos segun el caso
-- =============================================

CREATE TABLE Categoria (
    id_categoria INT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    estado BIT NOT NULL DEFAULT 1
);
GO

-- =============================================
-- 2. TABLA MAESTRA: PRODUCTO
-- CAMBIAR: Nombre y campos segun el caso
-- =============================================

CREATE TABLE Producto (
    id_producto INT IDENTITY(1,1) PRIMARY KEY,
    id_categoria INT NOT NULL,

    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,

    -- NO MODIFICAR: Eliminacion logica
    estado BIT NOT NULL DEFAULT 1,

    -- Restricciones
    CONSTRAINT FK_Producto_Categoria
        FOREIGN KEY (id_categoria)
        REFERENCES Categoria(id_categoria),

    CONSTRAINT CK_Producto_Precio
        CHECK (precio > 0),

    CONSTRAINT CK_Producto_Stock
        CHECK (stock >= 0)
);
GO

-- =============================================
-- 3. TABLA TRANSACCIONAL: MOVIMIENTO
-- CAMBIAR: Segun la operacion del negocio
-- =============================================

CREATE TABLE Movimiento (
    id_movimiento INT IDENTITY(1,1) PRIMARY KEY,
    id_producto INT NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    cantidad INT NOT NULL,
    fecha DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    estado BIT NOT NULL DEFAULT 1,

    CONSTRAINT FK_Movimiento_Producto
        FOREIGN KEY (id_producto)
        REFERENCES Producto(id_producto),

    CONSTRAINT CK_Movimiento_Tipo
        CHECK (tipo IN ('ENTRADA', 'SALIDA')),

    CONSTRAINT CK_Movimiento_Cantidad
        CHECK (cantidad > 0)
);
GO

-- =============================================
-- 4. INSERTAR CATEGORIAS
-- CAMBIAR: Datos segun el caso
-- =============================================

INSERT INTO Categoria (nombre)
VALUES
('Tecnologia'),
('Oficina'),
('Accesorios'),
('Limpieza'),
('Otros');
GO

-- =============================================
-- 5. INSERTAR 10 PRODUCTOS
-- CAMBIAR: Datos segun el caso
-- =============================================

INSERT INTO Producto
(id_categoria, codigo, nombre, precio, stock)
VALUES
(1, 'P001', 'Laptop', 2500.00, 10),
(1, 'P002', 'Monitor', 650.00, 15),
(3, 'P003', 'Mouse', 45.00, 30),
(3, 'P004', 'Teclado', 85.00, 20),
(2, 'P005', 'Cuaderno', 12.00, 50),
(2, 'P006', 'Lapicero', 3.50, 100),
(1, 'P007', 'Impresora', 750.00, 8),
(3, 'P008', 'Audifonos', 90.00, 25),
(4, 'P009', 'Desinfectante', 18.00, 40),
(4, 'P010', 'Detergente', 15.00, 35);
GO

-- =============================================
-- 6. INSERTAR MOVIMIENTOS
-- =============================================

INSERT INTO Movimiento
(id_producto, tipo, cantidad)
VALUES
(1, 'ENTRADA', 10),
(2, 'ENTRADA', 15),
(3, 'ENTRADA', 30),
(4, 'ENTRADA', 20),
(5, 'ENTRADA', 50),
(6, 'ENTRADA', 100),
(7, 'ENTRADA', 8),
(8, 'ENTRADA', 25),
(9, 'ENTRADA', 40),
(10, 'ENTRADA', 35);
GO

-- =============================================
-- 7. VERIFICAR REGISTROS
-- =============================================

SELECT * FROM Categoria;
SELECT * FROM Producto;
SELECT * FROM Movimiento;
GO