
# ISO2-2026-Grupo3C1.03-Testing-P3

## 1. Información general

- **Asignatura:** Ingeniería del Software II.
- **Universidad:** Universidad de Castilla-La Mancha.
- **Titulación:** Grado en Ingeniería Informática.
- **Curso académico:** 2026/2027.
- **Grupo:** 3C1.03.
- **Problema 3:** Sistema de recomendaciones de riego de invernaderos.

## 2. Integrantes y reparto de responsabilidades

| Integrante | Usuario de GitHub |
|---|---|
| Cristina Rodríguez Sánchez-Gil | @cristinarodriguez06 |
| Ana Navamuel Hazas | PENDIENTE DE COMPLETAR |

### Reparto de tareas

| Actividad | Responsable |
|---|---|
| Implementación del programa Java | Cristina Rodríguez Sánchez-Gil, según el reparto acordado |
| Diseño de los casos de prueba | Pendiente de confirmar el reparto definitivo |
| Elaboración de la memoria teórica | Ana Navamuel Hazas, según el reparto acordado |
| Implementación inicial de pruebas JUnit | Cristina Rodríguez Sánchez-Gil, con asistencia de Codex |
| Revisión y validación definitiva de las pruebas | Pendiente de completar |

## 3. Descripción del problema

El objetivo del proyecto es desarrollar una aplicación capaz
de generar recomendaciones sobre el ciclo de riego de un
invernadero a partir de diferentes condiciones ambientales.

Las variables de entrada del sistema son:

- Humedad del suelo.
- Temperatura ambiente.
- Previsión meteorológica de lluvia.
- Franja horaria.

El sistema analiza estas variables y devuelve una recomendación
de acuerdo con las reglas de negocio establecidas en el enunciado.

## 4. Reglas de negocio

| Regla | Condiciones | Recomendación |
|---|---|---|
| R1 | Humedad inferior al 20 %, temperatura superior a 25 °C y ausencia de previsión de lluvia | Riego intenso |
| R2 | Humedad entre el 20 % y el 40 %, temperatura superior a 25 °C y ausencia de previsión de lluvia | Riego ligero |
| R3 | Humedad inferior al 40 % y previsión de lluvia inminente | No regar |
| R4 | Humedad superior al 60 % y temperatura inferior a 5 °C | Drenaje de emergencia |
| R5 | Riego ordinario durante la franja de máxima insolación | Posponer riego |
| R6 | Humedad inferior al 10 % durante la máxima insolación, salvo lluvia inminente | Riego crítico |

Las prioridades y excepciones se detallan en las decisiones
de diseño adoptadas.

## 5. Arquitectura e implementación

El proyecto se ha desarrollado utilizando Java y Maven,
separando la lógica de negocio de la presentación para
favorecer la mantenibilidad y la testabilidad.

### Paquete dominio

- `CondicionesAmbientales.java`: encapsula y valida los datos
  ambientales recibidos por el sistema.
- `ControladorRiego.java`: implementa las reglas de negocio
  y determina la recomendación correspondiente.
- `PrevisionLluvia.java`: enumerado que representa los posibles
  estados de previsión meteorológica.
- `TipoRecomendacion.java`: enumerado que representa las
  posibles recomendaciones del sistema.

### Paquete presentacion

- `Main.java`: permite ejecutar el programa y comprobar
  manualmente las recomendaciones generadas.

## 6. Decisiones de diseño

Para resolver las situaciones ambiguas del enunciado y
facilitar el diseño de pruebas, se han adoptado las
siguientes decisiones:

- Separación de la lógica de negocio y la presentación.
- Encapsulamiento de los datos mediante atributos privados
  e inmutables.
- Validación de los datos ambientales en el constructor.
- La humedad debe pertenecer al intervalo [0, 100].
- La temperatura no puede ser inferior al cero absoluto.
- La humedad y la temperatura deben ser valores finitos.
- No se permiten valores nulos en los objetos de entrada,
  la previsión meteorológica ni la hora.
- Los datos incorrectos provocan una IllegalArgumentException.
- Se utilizan enumerados para representar los estados
  meteorológicos y las recomendaciones.
- Se distinguen tres estados meteorológicos: ausencia de
  lluvia, lluvia prevista en las próximas 24 horas pero
  no inminente y lluvia inminente.
- La máxima insolación comprende desde las 12:00 inclusive
  hasta las 16:00 exclusive.
- El riego ligero incluye los límites del 20 % y del 40 %.
- El drenaje de emergencia tiene la máxima prioridad.
- La lluvia inminente con humedad inferior al 40 % tiene
  prioridad sobre el riego crítico.
- El riego crítico puede activarse aunque exista previsión
  de lluvia no inminente o la temperatura no supere los 25 °C.
- El aplazamiento únicamente se aplica cuando corresponde
  realizar un riego ordinario.
- Si no se cumple ninguna regla, se devuelve NO_REGAR.

Estas decisiones permiten obtener un comportamiento
determinista y facilitan la elaboración de casos de prueba.

## 7. Tecnologías utilizadas

- Java 21.
- Maven.
- Git.
- GitHub.
- Visual Studio Code.

Para la fase de testing se han utilizado JUnit 5,
Maven Surefire y JaCoCo.

## 8. Compilación y ejecución

Para compilar el proyecto:

    mvn compile

Para ejecutar la aplicación:

    java -cp target/classes es.uclm.esi.iso2.presentacion.Main

## 9. Diseño e implementación de pruebas

El diseño de pruebas se fundamenta en las técnicas estudiadas
en el Tema 4 de Ingeniería del Software II:

- Clases de equivalencia.
- Análisis de valores límite.
- Conjetura de errores.
- Combinatoria.
- Each Use.
- Pairwise.
- Cobertura de decisiones.
- Cobertura MC/DC.

Los casos de prueba definitivos deberán mantener
correspondencia con la memoria del trabajo teórico.

La implementación inicial de laboratorio y sus informes
están pendientes de reincorporación y validación definitiva
en el repositorio.

## 10. Uso de inteligencia artificial

Durante el desarrollo del proyecto se han utilizado
herramientas de inteligencia artificial como apoyo a
las actividades de implementación, documentación y testing.

### ChatGPT

Se ha utilizado para:

- Analizar los requisitos del problema.
- Identificar ambigüedades en el enunciado.
- Proponer la estructura del proyecto.
- Asistir en la generación del código Java.
- Justificar las decisiones de diseño.
- Revisar los casos de prueba y sus resultados.
- Apoyar la elaboración de documentación técnica.

Modelo exacto de las sesiones: pendiente de confirmar.

Cuantización: información no disponible para los integrantes.

### OpenAI Codex

Se ha utilizado como agente de programación integrado
en el entorno de desarrollo para:

- Analizar el código fuente.
- Configurar JUnit, Surefire y JaCoCo.
- Generar una implementación inicial de las pruebas unitarias.
- Generar casos de prueba combinatorios.
- Ejecutar comandos Maven.
- Obtener informes de ejecución y cobertura.
- Generar documentación técnica de apoyo.

Modelo exacto utilizado: pendiente de confirmar.

Cuantización: información no disponible para los integrantes.

### Validación de los resultados

El programa se ha compilado y ejecutado para comprobar
su funcionamiento.

Los resultados generados mediante inteligencia artificial
deben contrastarse con el enunciado, las reglas de negocio,
los casos de prueba diseñados y los informes de ejecución.

## 11. Repositorio y documentación

- [Repositorio del problema 3](https://github.com/cristinarodriguez06/ISO2-2026-Grupo3C1.03-Testing-P3)
- [Wiki del problema 3](https://github.com/cristinarodriguez06/ISO2-2026-Grupo3C1.03-Testing-P3/wiki)

La Wiki recogerá la descripción del problema, las decisiones
de diseño, la documentación del equipo, el diseño de las
pruebas y los resultados de la fase de laboratorio.
