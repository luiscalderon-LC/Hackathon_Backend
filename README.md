# Hackathon - Backend

## Descripción

Proyecto Backend desarrollado con Spring Boot y SQL Server para la gestión de productos. Permite registrar, actualizar, listar, eliminar y restaurar registros, además de importar datos mediante CSV y generar reportes en PDF y Excel.

## Tecnologías utilizadas

- Java 25
- Spring Boot
- Maven
- SQL Server 2025
- Docker y Docker Compose
- Swagger
- Apache Commons CSV
- Apache POI
- OpenPDF

## Funcionalidades

- Registro y actualización de productos.
- Listado de registros activos e inactivos.
- Eliminación y restauración lógica.
- Validación de datos.
- Importación masiva mediante CSV.
- Exportación de reportes PDF y Excel.

## Base de datos

- Categoria: tabla maestra.
- Producto: tabla maestra.
- Movimiento: tabla transaccional.

Los scripts SQL se encuentran en la carpeta `database`.

## Ejecución del proyecto

**1. Levantar la base de datos**

```
docker compose --env-file .env -f docker-compose/docker-composeBD.yml up -d
```

**2. Construir la imagen del Backend**

```
docker build -t 61076263/hackathon-backend:1.0 -f dockerfile/Dockerfile .
```

**3. Levantar el Backend**

```
docker compose --env-file .env -f docker-compose/docker-composeBE.yml up -d
```

**4. Verificar los contenedores**

```
docker ps
```

## Documentación de la API

Swagger: http://localhost:8080/swagger-ui/index.html

## Autor

Luis Calderon Rufasto

Hackathon 2026