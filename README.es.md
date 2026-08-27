## SIMULADOR DE CUENTA BANCARIA EN JAVA

[English](README.md) | [Español](README.es.md)

Un sencillo simulador de cuenta bancaria por línea de comandos desarrollado en Java para practicar conceptos fundamentales de programación y Programación Orientada a Objetos (POO).

Este proyecto permite crear una cuenta bancaria, consultar los datos de la cuenta, comprobar el saldo actual, realizar depósitos, retirar dinero e interactuar con la aplicación mediante un menú en la consola.

## FUNCIONALIDADES

- Crear una cuenta bancaria
- Almacenar los datos del titular
- Almacenar el número de cuenta y de sucursal
- Mostrar los datos de la cuenta
- Consultar el saldo actual
- Realizar depósitos
- Realizar retiradas
- Impedir retiradas superiores al saldo disponible
- Validar importes de depósito y retirada no válidos
- Menú interactivo mediante consola
- Cerrar la aplicación de forma segura

## TECNOLOGÍAS

- Java 21
- Programación Orientada a Objetos (POO)
- Java Scanner
- Estructuras condicionales
- Sentencias Switch
- Bucles
- Métodos
- Constructores
- Encapsulación

## ESTRUCTURA DEL PROYECTO

java-bank-account-simulator/

src/

Main.java

BankAccount.java

.gitignore

README.md

README.es.md

## PRINCIPALES CONCEPTOS PRACTICADOS

Este proyecto fue creado para practicar conceptos fundamentales de Java, entre ellos:

- Clases y objetos
- Constructores
- Encapsulación
- Atributos privados
- Métodos
- Variables y tipos de datos
- Lógica condicional
- Sentencias Switch
- Bucles do-while
- Entrada de datos mediante Scanner
- Creación de objetos
- Llamadas a métodos
- Reglas de negocio básicas
- Validación de datos

La clase `Main` es responsable de la interacción con el usuario mediante la línea de comandos, mientras que la clase `BankAccount` contiene la información de la cuenta y las operaciones bancarias.

Esta separación permite aplicar conceptos básicos de Programación Orientada a Objetos y separación de responsabilidades.

## CÓMO EJECUTAR EL PROYECTO

Asegúrate de tener instalado Java 21 o una versión posterior.

Clona el repositorio:

git clone https://github.com/Izabelle-Silva/java-bank-account-simulator.git

Accede al directorio del proyecto:

cd java-bank-account-simulator

Ejecuta la aplicación:

java src/Main.java

## EJEMPLO

Al iniciar la aplicación, se solicita al usuario que introduzca los datos de la cuenta.

Ejemplo:

Account holder name: Izabelle

Account number: 0089

Branch number: 0087

Initial balance: € 500.00

Después de crear la cuenta, se muestra el siguiente menú:

===== MENU =====

1 - Account details

2 - Check balance

3 - Deposit

4 - Withdraw

5 - Exit

Choose an option:

El usuario puede seleccionar una opción para consultar los datos de la cuenta, comprobar el saldo actual, realizar depósitos, retirar dinero o cerrar la aplicación.

## REGLAS DE NEGOCIO

La aplicación implementa reglas bancarias básicas.

Los depósitos deben tener un importe superior a cero.

Las retiradas deben tener un importe superior a cero.

No se puede realizar una retirada cuando el importe solicitado es superior al saldo disponible en la cuenta.

Cuando se intenta realizar una operación no válida, la aplicación muestra un mensaje informativo sin modificar el saldo de la cuenta.

## OBJETIVOS DE APRENDIZAJE

El objetivo principal de este proyecto es reforzar mis conocimientos sobre los fundamentos de Java y la Programación Orientada a Objetos mediante una aplicación práctica y sencilla.

El proyecto se centra en la creación de código Java organizado, la separación de responsabilidades entre clases, la implementación de reglas de negocio básicas y el desarrollo de una aplicación interactiva mediante consola.

## POSIBLES MEJORAS FUTURAS

Entre las posibles mejoras para futuras versiones se incluyen:

- Gestión de excepciones
- Mejora de la validación de datos
- Historial de transacciones
- Gestión de múltiples cuentas bancarias
- Transferencias entre cuentas
- Pruebas unitarias
- Estructura de proyecto con Maven
- Integración con base de datos
- Desarrollo de una API REST con Spring Boot

Estas funcionalidades no se incluyen intencionadamente en la versión actual, ya que este proyecto está enfocado en los fundamentos de Java y los conceptos básicos de Programación Orientada a Objetos.

## OBJETIVO DEL PROYECTO

Este proyecto forma parte de mi proceso de aprendizaje de Java y fue desarrollado para reforzar mis conocimientos sobre los fundamentos del lenguaje y la Programación Orientada a Objetos.

Representa uno de los primeros pasos en la construcción de mi portafolio como desarrolladora Java.

Los próximos proyectos incorporarán progresivamente conceptos más avanzados como Collections, gestión de excepciones, pruebas automatizadas, Maven, bases de datos, APIs REST y Spring Boot.

## AUTORA

Desarrollado por Izabelle Silva.