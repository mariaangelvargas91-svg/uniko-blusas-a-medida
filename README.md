# Uniko Web - Blusas a medida (GA7-220501096-AA2-EV02)
Módulo web de gestión de clientes y medidas con Servlets, JSP, Hibernate (ORM) y MySQL.

## Requisitos
JDK 17, MySQL 8, Apache Tomcat 10.1, IntelliJ IDEA (Maven).

## Ejecución
1. Tener MySQL encendido. La base `uniko_db` se crea con `sql/uniko_db.sql`
   (Hibernate también crea la tabla `cliente` si no existe).
2. Editar la clave de MySQL en `src/main/resources/hibernate.cfg.xml`.
3. Configurar Tomcat 10.1 en IntelliJ con el artefacto `uniko-web:war exploded` y contexto `/uniko`.
4. Abrir http://localhost:8080/uniko/

Alternativa sin instalar Tomcat: `mvn package cargo:run`.
