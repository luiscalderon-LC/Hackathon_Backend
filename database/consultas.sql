USE HackathonDB;
GO

-- =============================================
-- 1. INNER JOIN
-- Productos con sus categorias
-- =============================================

SELECT
    p.id_producto,
    p.codigo,
    p.nombre AS producto,
    c.nombre AS categoria,
    p.precio,
    p.stock
FROM Producto p
INNER JOIN Categoria c
    ON p.id_categoria = c.id_categoria
WHERE p.estado = 1;
GO

-- =============================================
-- 2. LEFT JOIN
-- Categorias con o sin productos
-- =============================================

SELECT
    c.nombre AS categoria,
    p.nombre AS producto,
    p.precio
FROM Categoria c
LEFT JOIN Producto p
    ON c.id_categoria = p.id_categoria
    AND p.estado = 1;
GO

-- =============================================
-- 3. JOIN ENTRE TRES TABLAS
-- =============================================

SELECT
    m.id_movimiento,
    p.nombre AS producto,
    c.nombre AS categoria,
    m.tipo,
    m.cantidad,
    m.fecha
FROM Movimiento m
INNER JOIN Producto p
    ON m.id_producto = p.id_producto
INNER JOIN Categoria c
    ON p.id_categoria = c.id_categoria;
GO

-- =============================================
-- 4. VISTA ESTANDAR
-- =============================================

CREATE OR ALTER VIEW v_ProductosCategoria
AS
SELECT
    p.id_producto,
    p.codigo,
    p.nombre AS producto,
    c.nombre AS categoria,
    p.precio,
    p.stock,
    p.estado
FROM Producto p
INNER JOIN Categoria c
    ON p.id_categoria = c.id_categoria;
GO

SELECT * FROM v_ProductosCategoria;
GO

-- =============================================
-- 5. VISTA AGRUPADA
-- =============================================

CREATE OR ALTER VIEW v_ResumenCategoria
AS
SELECT
    c.id_categoria,
    c.nombre AS categoria,
    COUNT(p.id_producto) AS total_productos,
    SUM(p.stock) AS stock_total
FROM Categoria c
INNER JOIN Producto p
    ON c.id_categoria = p.id_categoria
WHERE p.estado = 1
GROUP BY c.id_categoria, c.nombre;
GO

SELECT * FROM v_ResumenCategoria;
GO

-- =============================================
-- 6. LISTAR ACTIVOS
-- =============================================

SELECT * FROM Producto
WHERE estado = 1;

-- =============================================
-- 7. ACTUALIZAR REGISTRO
-- =============================================

UPDATE Producto
SET precio = 2600.00
WHERE id_producto = 1;

-- =============================================
-- 8. ELIMINACION LOGICA
-- =============================================

UPDATE Producto
SET estado = 0
WHERE id_producto = 1;

-- =============================================
-- 9. LISTAR ELIMINADOS
-- =============================================

SELECT * FROM Producto
WHERE estado = 0;

-- =============================================
-- 10. RESTAURACION LOGICA
-- =============================================

UPDATE Producto
SET estado = 1
WHERE id_producto = 1;
GO