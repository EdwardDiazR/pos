# 🚀 POS Backend

> Backend de un **Sistema de Punto de Venta (POS)** moderno, desarrollado con **Java** y **Spring Boot**, diseñado desde sus inicios para soportar una arquitectura **Multi-Tenant**, escalable y preparada para convertirse en una plataforma **SaaS**.

---

## 📌 Descripción

Este proyecto nace con el objetivo de construir una plataforma de punto de venta robusta que pueda ser utilizada por diferentes tipos de negocios, como:

* ☕ Cafeterías
* 🛒 Colmados
* 🏪 Tiendas
* 🍽️ Restaurantes
* 💊 Farmacias
* 🛠️ Ferreterías
* 🛍️ Comercios minoristas

La arquitectura está diseñada para crecer hacia una solución empresarial, incorporando buenas prácticas utilizadas en sistemas ERP y Core Bancarios modernos.

---

# ✨ Características

* ✅ Arquitectura Multi-Tenant
* ✅ Gestión de Productos
* ✅ Gestión de Categorías
* ✅ Procesamiento de Ventas
* ✅ Cálculo de Impuestos
* ✅ Gestión de Inventario
* ✅ Generación automática de SKU
* ✅ Secuencias por Tenant
* ✅ API REST
* ✅ Arquitectura por capas
* ✅ DTO + MapStruct
* ✅ Validaciones
* ✅ Manejo centralizado de excepciones
* 🔄 Autenticación JWT
* 🔄 Roles y permisos
* 🔄 Gestión de sucursales
* 🔄 Dashboard
* 🔄 Reportes

---

# 🏗️ Arquitectura

```text
                Cliente
                   │
                   ▼
          Spring Security
                   │
                   ▼
         Autenticación JWT
                   │
                   ▼
            REST Controllers
                   │
                   ▼
              Services
                   │
                   ▼
           Repositories (JPA)
                   │
                   ▼
            Oracle Database
```

---

# 🌍 Arquitectura Multi-Tenant

Cada empresa posee su propia información utilizando un identificador de Tenant.

```text
Business (Tenant)
│
├── Usuarios
├── Productos
├── Categorías
├── Ventas
├── Detalle de Ventas
├── Inventario
├── Configuraciones
└── Secuencias
```

Todos los datos de negocio se encuentran aislados mediante el campo:

```text
TENANT_ID
```

---

# ⚙️ Tecnologías

| Tecnología      | Uso                            |
| --------------- | ------------------------------ |
| Java 21         | Lenguaje principal             |
| Spring Boot     | Framework Backend              |
| Spring Security | Seguridad                      |
| Spring Data JPA | Persistencia                   |
| Hibernate       | ORM                            |
| Oracle Database | Base de datos                  |
| Maven           | Gestión de dependencias        |
| JWT             | Autenticación                  |
| Lombok          | Reducción de código repetitivo |
| MapStruct       | Conversión Entity ↔ DTO        |

---

# 📦 Módulos

Actualmente el proyecto contempla los siguientes módulos:

* Business (Tenant)
* Usuarios
* Productos
* Categorías
* Ventas
* Detalle de Ventas
* Inventario
* Autenticación

Próximamente:

* Sucursales
* Clientes
* Proveedores
* Compras
* Caja
* Promociones
* Programa de Fidelización
* Reportes
* Dashboard
* Auditoría

---

# 📂 Estructura del Proyecto

```text
src
└── main
    ├── config
    ├── controller
    ├── dto
    ├── entity
    ├── exception
    ├── mapper
    ├── repository
    ├── security
    ├── service
    ├── util
    └── validation
```

---

# 🔐 Seguridad

El proyecto implementará autenticación basada en **JWT**.

Cada token contendrá información como:

* Usuario
* Tenant
* Roles
* Permisos

La autorización será administrada mediante **Spring Security** utilizando anotaciones como:

```java
@PreAuthorize("hasRole('ADMIN')")
```

---

# 🗄️ Base de Datos

El sistema utiliza Oracle Database y está diseñado para garantizar integridad y rendimiento mediante:

* Índices
* Restricciones UNIQUE
* Claves Foráneas
* Transacciones
* Consultas optimizadas
* Secuencias por Tenant

---

# 🎯 Objetivos del Proyecto

* Arquitectura limpia (Clean Architecture)
* Código mantenible
* Escalabilidad horizontal
* Preparado para SaaS
* Alto rendimiento
* Seguridad
* Buenas prácticas empresariales
* Fácil mantenimiento

---

# 🛣️ Roadmap

## ✔ Implementado

* Gestión de Productos
* Gestión de Categorías
* Ventas
* Cálculo de Impuestos
* SKU Automático
* Secuencias por Tenant

## 🚧 En Desarrollo

* JWT
* Roles y Permisos
* Inventario
* Dashboard
* Reportes

## 📅 Futuro

* Docker
* Kubernetes
* CI/CD
* Cache con Redis
* Mensajería
* API Pública
* Integración con pasarelas de pago
* Facturación electrónica

---

## 👨‍💻 Autor

**Edward A. Díaz R.**

Desarrollado con Java, Spring Boot y Oracle Database, siguiendo principios de arquitectura empresarial y con el objetivo de construir una plataforma POS moderna, escalable y preparada para entornos empresariales.
