# Desarrollo de API REST con validaciones y manejo de errores

En el contexto de una plataforma de gestión de préstamos bancarios, debes desarrollar una API REST que permita a los clientes solicitar préstamos. La API debe validar los datos de entrada y manejar adecuadamente los errores que puedan surgir durante el proceso.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Java Spring Boot |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Definición de la API y validación básica

**Objetivo:** Definir la estructura de la API y aplicar validaciones básicas a los datos de entrada.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Identifica los campos necesarios para una solicitud de préstamo (por ejemplo, monto, plazo, tipo de préstamo).
- Define las rutas y métodos HTTP para la API.
- Aplica validaciones básicas a los campos de entrada (por ejemplo, monto positivo, plazo válido).

**Entregable:** Especificación de la API y código que implementa las validaciones básicas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera los tipos de datos y formatos adecuados para cada campo.
- Piensa en los posibles valores inválidos y cómo manejarlos.

</details>

### Fase 2: Manejo de errores y respuestas HTTP

**Objetivo:** Implementar el manejo de errores y asegurar que la API devuelva las respuestas HTTP adecuadas.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Identifica los posibles errores que pueden ocurrir durante el proceso de solicitud de préstamo (por ejemplo, datos inválidos, servicio externo no disponible).
- Implementa el manejo de errores y asegura que la API devuelva las respuestas HTTP adecuadas (por ejemplo, 400 Bad Request para datos inválidos, 503 Service Unavailable para servicio externo no disponible).

**Entregable:** Código que implementa el manejo de errores y devuelve las respuestas HTTP adecuadas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera los diferentes tipos de errores y las respuestas HTTP correspondientes.
- Piensa en cómo comunicar los errores al usuario de la API de manera clara y concisa.

</details>

### Fase 3: Integración y pruebas

**Objetivo:** Integrar la API con un servicio externo y realizar pruebas exhaustivas.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Integra la API con un servicio externo que simule la aprobación o rechazo de la solicitud de préstamo.
- Realiza pruebas exhaustivas de la API, incluyendo casos de éxito y error.

**Entregable:** Código integrado con el servicio externo y reporte de pruebas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo simular la respuesta del servicio externo.
- Piensa en diferentes escenarios de prueba para cubrir casos de éxito y error.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una API REST y por qué se utiliza en este contexto?
- **paraQueSirve**: ¿Para qué sirve validar los datos de entrada en una API REST?
- **comoSeUsa**: ¿Cómo se usa el manejo de errores en una API REST para mejorar la experiencia del usuario?
- **erroresComunes**: ¿Cuáles son los errores comunes que pueden ocurrir al desarrollar una API REST y cómo se pueden evitar?

## Criterios de Evaluacion

- Definición de la estructura de la API y aplicación de validaciones básicas.
- Implementación del manejo de errores y devolución de respuestas HTTP adecuadas.
- Integración con un servicio externo y realización de pruebas exhaustivas.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Definición de la API y validación básica | Validación de modelos de entrada | `src/main/java/service/ProductService.java:ProductService` | La API debe aceptar solicitudes con datos válidos y rechazar las inválidas con mensajes de error claros.; Los modelos de entrada deben validar campos obligatorios y formatos. | — | — |
| f1 — Definición de la API y validación básica | Exposición de endpoints REST con validaciones | `src/main/java/controller/ProductController.java:ProductController` | La API debe aceptar solicitudes con datos válidos y rechazar las inválidas con mensajes de error claros.; Los modelos de entrada deben validar campos obligatorios y formatos. | — | — |
| f2 — Manejo de errores y respuestas HTTP | Transformación de excepciones en respuestas estructuradas | `src/main/java/service/ErrorHandlerService.java:ErrorHandlerService` | La API debe devolver códigos de estado HTTP apropiados para cada tipo de error.; Los errores deben ser capturados y transformados en respuestas estructuradas. | — | — |
| f2 — Manejo de errores y respuestas HTTP | Centralización del manejo de errores en la API | `src/main/java/exception/GlobalExceptionHandler.java:GlobalExceptionHandler` | La API debe devolver códigos de estado HTTP apropiados para cada tipo de error.; Los errores deben ser capturados y transformados en respuestas estructuradas. | — | — |
| f3 — Integración y pruebas | Integración con servicios externos | `src/main/java/client/ExternalServiceClient.java:ExternalServiceClient` | La API debe integrarse correctamente con el servicio externo.; Las pruebas deben cubrir casos de éxito y error en la integración. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Herramientas

- **Spring Boot**: Tecnologia del perfil del candidato: el reto se resuelve con ella.

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
