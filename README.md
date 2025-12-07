# Ejercicio gestión Clientes y Pedidos JPA

## Descripción

Este repositorio aloja el desarrollo práctico correspondiente al **examen de la asignatura de Acceso a Datos (1º Trimestre - 2º DAM).** El proyecto consiste en una aplicación de consola construida con **Java Persistence API (JPA)** para gestionar las operaciones **CRUD (Crear, Leer, Actualizar, Eliminar)** de las entidades `Cliente` y `Pedido`, interactuando con una base de datos relacional.

Cabe destacar que el código presentado en este repositorio es una versión revisada y finalizada del examen original. Se han incorporado las correcciones pertinentes y se han implementado mejoras arquitectónicas posteriores a la evaluación para que sea funcional y optimizado, demostrando así la adquisición de los conceptos fundamentales del mapeo objeto-relacional (ORM).

## Objetivo

El objetivo principal de este proyecto es aplicar los conocimientos de JPA para desarrollar una solución bien estructurada que separe la lógica de negocio, el acceso a datos y la interfaz de usuario. Se busca demostrar la capacidad de:

- Mapear entidades Java a tablas de una base de datos.
- Gestionar el ciclo de vida de las entidades y las transacciones con `EntityManager`.
- Implementar el patrón de diseño DAO (Data Access Object).
- Manejar relaciones entre entidades (en este caso, `ManyToOne`).
- Construir una interfaz de usuario de consola para interactuar con el sistema.

## Estructura del Repositorio

El proyecto está organizado en los siguientes paquetes para una clara separación de responsabilidades:

- `model`: Contiene las clases de entidad JPA (`Cliente`, `Pedido`, `Comercial`) que representan las tablas de la base de datos. Están anotadas con metadatos de persistencia como `@Entity`, `@Table`, `@Id`, `@ManyToOne`, etc.
- `dao`: Implementa el patrón Data Access Object. Las clases `GestionCliente`, `GestionPedido` y `GestionComercial` encapsulan toda la lógica de acceso a la base de datos, utilizando `EntityManager` para realizar las operaciones CRUD.
- `menu`: Se encarga de la interfaz de usuario por consola. Contiene las clases que muestran los menús, procesan la entrada del usuario y llaman a los métodos correspondientes en las clases `dao`.
- `util`: Incluye clases de utilidad, como `JpaUtil`, que es responsable de crear y gestionar la instancia de `EntityManagerFactory`, un componente central de JPA.
- `App.java`: Es la clase principal y el punto de entrada de la aplicación. Inicia el menú principal desde el cual el usuario puede navegar a las gestiones de clientes o pedidos.

## Requisitos

- Java Development Kit (JDK) 8 o superior.
- Proveedor de JPA: Hibernate 5.4.
- Base de Datos: MySQL Server 8.0.33.
- Driver JDBC: MySQL Connector/J (compatible con versión 8).
- Configuración: Archivo persistence.xml ubicado en src/META-INF.

## Nota

La estructura del ejercicio ha sido establecida por el profesor de la asignatura, permitiendo libertad en la implementación de la lógica. Este repositorio tiene fines educativos y refleja el progreso en el aprendizaje de JPA durante el segundo curso de DAM.

## Reflexión sobre el Aprendizaje Adquirido

A través de la realización y corrección de este proyecto, he podido consolidar varios conceptos clave:

- He aprendido a mapear clases Java a tablas de una base de datos utilizando anotaciones de JPA como `@Entity`, `@Table`, `@Id`, `@Column`, y `@GeneratedValue`.
- He profundizado en la gestión de relaciones entre entidades, específicamente `@ManyToOne`, para conectar `Pedido` con `Cliente` y `Comercial`, entendiendo mejor cómo JPA maneja las claves foráneas.
- He ganado experiencia práctica en la implementación del patrón DAO (Data Access Object), lo que me ha permitido separar la lógica de negocio de la lógica de acceso a datos, resultando en un código más modular, reutilizable y fácil de mantener.
- Me he familiarizado con el ciclo de vida de las transacciones en JPA, utilizando `EntityManager` y `EntityTransaction` para asegurar la atomicidad y consistencia de las operaciones en la base de datos.
- He mejorado mis habilidades en la construcción de aplicaciones de consola interactivas, gestionando la entrada del usuario y estructurando la navegación a través de diferentes menús de forma organizada.
