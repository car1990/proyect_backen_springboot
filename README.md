# Products API (Spring Boot)

CRUD de productos con persistencia en H2 **(archivo)**, seed de datos, CORS para desarrollo y tests con JaCoCo.

## Ejecutar

```bash
mvn spring-boot:run
```

API base: `http://localhost:8080/api/products`

- `GET /api/products`
- `GET /api/products/{id}`
- `POST /api/products`
- `PUT /api/products/{id}`
- `DELETE /api/products/{id}`
- `GET /api/products/offers`

Consola H2: `http://localhost:8080/h2-console` — JDBC URL: `jdbc:h2:file:./data/products`

## Tests + Cobertura

```bash
mvn clean test
# Reporte: target/site/jacoco/index.html
```

## Notas
- DB H2 en modo archivo => persiste en `./data/products.mv.db`.
- Cambiar a Postgres es sencillo (agrega dependencia y `spring.datasource.url`, usuario y pass).


## Base de Datos

**Elección:** MySQL/MariaDB administrado vía **phpMyAdmin** (entorno local: `http://localhost/phpmyadmin/`)

### ¿Por qué MySQL/MariaDB + phpMyAdmin?
- **Madurez y estabilidad:** motor relacional ACID, ampliamente usado en producción.
- **Modelado relacional claro:** claves foráneas, índices y joins para productos/ofertas/favoritos.
- **Herramientas y DX:** phpMyAdmin simplifica altas/bajas/cambios, exportaciones (SQL, CSV) y backups (`mysqldump`).
- **Costo y portabilidad:** corre en local (XAMPP/WAMP/Laragon o Docker) y es fácil migrar luego a un servicio gestionado.
- **Rendimiento:** índices por columnas de filtrado (ej. `on_offer`) y búsqueda por nombre; caching en capa API si se requiere.

> Nota: **La app Flutter *no* se conecta directo a la BD**. Todo acceso se hace vía API REST (usando `Dio`). Esto evita exponer credenciales en el cliente y centraliza seguridad/validación en el backend.


