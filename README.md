# API de Productos y Categorías

API REST desarrollada como evaluación de la materia de Programación Web (backend). Permite registrar y consultar categorías y productos, donde cada producto pertenece a una categoría.

## Tecnologías

- Java 17
- Jakarta EE: JAX-RS, JPA, CDI y EJB
- WildFly (BOM 38.0.1.Final) y wildfly-maven-plugin
- Maven
- JUnit 5 y Arquillian para pruebas de integración

## Estructura

- `modelo`: entidades JPA `Categoria` (tabla `TBL_CATEGORIA`) y `Productos` (tabla `TBL_PRODUCTO`).
- `dao`: acceso a datos de cada entidad.
- `gestion`: lógica de negocio.
- `services`: recursos REST, filtro CORS y modelo de error.

## Endpoints

La aplicación expone sus recursos bajo `/api`.

| Método | Ruta | Descripción |
| --- | --- | --- |
| GET | `/api/categorias` | Lista todas las categorías. |
| POST | `/api/categorias` | Registra una categoría. Requiere `id` y `nombre`. |
| GET | `/api/productos` | Lista todos los productos. |
| POST | `/api/productos` | Registra un producto. Requiere `id`, `nombre`, `precio` mayor a cero y una `categoria` con `id`. |

Los errores se devuelven en JSON con el código HTTP correspondiente (400 para datos inválidos y 500 para errores internos).

## Ejecución

Requisitos: JDK 17, Maven y un servidor WildFly en ejecución.

```bash
mvn install wildfly:deploy
```

Para retirar el despliegue:

```bash
mvn wildfly:undeploy
```

La unidad de persistencia `evalbackendespinozaPersistenceUnit` usa la fuente de datos por defecto de Jakarta EE (`java:comp/DefaultDataSource`) y recrea el esquema en cada despliegue. Para otro entorno, define una fuente de datos en WildFly y referénciala en `src/main/resources/META-INF/persistence.xml`.

## Pruebas

Las pruebas de integración con Arquillian requieren WildFly:

```bash
mvn clean verify -Parq-remote
```

Con el perfil `arq-managed`, Maven inicia el servidor indicado en la variable de entorno `JBOSS_HOME`:

```bash
mvn clean verify -Parq-managed
```

## Notas

El archivo `README.txt` conserva las notas originales del arquetipo `wildfly-jakartaee-webapp-archetype`.

## Autor

Jordy Espinoza
