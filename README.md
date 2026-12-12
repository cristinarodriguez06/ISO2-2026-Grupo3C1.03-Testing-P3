
# ISO2-2026-Grupo3C1.03-Testing-P3

## 1. Descripción del proyecto

Aplicación desarrollada en Java para generar recomendaciones
sobre el ciclo de riego de un invernadero en función de la
humedad del suelo, la temperatura ambiente, la previsión
meteorológica y la franja horaria.

Asignatura: Ingeniería del Software II.
Curso: 2026/2027.

## 2. Organización del equipo

### Pareja encargada de la implementación
- Cristina Rodríguez Sánchez - Gil.
- Ana Navamuel Hazas.

### Pareja encargada del trabajo teórico
- Pendiente de completar.

### Pareja encargada de las pruebas de laboratorio
- Pendiente de completar.

## 3. Estructura del proyecto

### Paquete dominio

- CondicionesAmbientales: almacena y valida los datos de entrada.
- PrevisionLluvia: representa los estados de previsión meteorológica.
- TipoRecomendacion: representa las posibles recomendaciones.
- ControladorRiego: implementa las reglas de negocio.

### Paquete presentacion

- Main: permite comprobar manualmente el funcionamiento del programa.

## 4. Decisiones de diseño

- Se separa la lógica de negocio de la presentación para
  reducir el acoplamiento y facilitar las pruebas unitarias.

- Los datos ambientales se encapsulan en una clase con
  atributos privados e inmutables.

- Las validaciones de los datos ambientales se realizan
  en el constructor.

- La humedad debe encontrarse entre el 0 % y el 100 %.

- La temperatura no puede ser inferior al cero absoluto.

- La humedad y la temperatura deben ser valores finitos.

- No se permiten valores nulos en la previsión de lluvia,
  la hora ni el objeto de condiciones ambientales recibido
  por el controlador.

- Los datos incorrectos provocan una IllegalArgumentException.

- Se utilizan enumerados para representar la previsión
  de lluvia y las recomendaciones.

- Se distinguen tres estados de previsión meteorológica:
  sin lluvia, lluvia prevista en las próximas 24 horas
  pero no inminente y lluvia inminente.

- La franja de máxima insolación comienza a las 12:00
  (inclusive) y termina a las 16:00 (exclusive).

- El riego ligero incluye los valores de humedad
  comprendidos entre el 20 % y el 40 %, ambos incluidos.

- El drenaje de emergencia tiene la máxima prioridad.

- La lluvia inminente con humedad inferior al 40 %
  tiene prioridad sobre el riego crítico.

- El riego crítico puede activarse durante la máxima
  insolación aunque exista previsión de lluvia no inminente
  o la temperatura sea igual o inferior a 25 grados.

- El aplazamiento del riego solo se aplica cuando
  corresponde realizar un riego ordinario.

- Si no se cumple ninguna regla, la recomendación
  será NO_REGAR.

## 5. Tecnologías utilizadas

- Java 21.
- Maven.
- Git.
- GitHub.

## 6. Compilación y ejecución

Compilar el proyecto:

    mvn compile

Ejecutar el programa:

    java -cp target/classes es.uclm.esi.iso2.presentacion.Main

## 7. Comprobación del funcionamiento

Se han realizado comprobaciones manuales de las seis
recomendaciones posibles:

- Riego intenso.
- Riego ligero.
- No regar.
- Drenaje de emergencia.
- Posponer riego.
- Riego crítico.

Las pruebas unitarias con JUnit y los informes de cobertura
se realizarán en la correspondiente fase de laboratorio.

## 8. Pruebas e informes de la fase 3

Con JDK 21 y Maven, ejecutar desde la raíz del proyecto en PowerShell.

    mvn clean test
    mvn clean verify
    mvn surefire-report:report-only

El segundo comando vuelve a ejecutar las pruebas y genera JaCoCo.
El tercero prepara el HTML a partir de los XML de Surefire.

- Abrir `target/reports/surefire.html` para consultar los resultados.
  Los XML y TXT están en `target/surefire-reports/`.
- Abrir `target/site/jacoco/index.html` para explorar la cobertura.
  La misma carpeta contiene `jacoco.xml` y `jacoco.csv`.

El [informe de testing](INFORME_TESTING.md) incluye las tablas provisionales,
el análisis MC/DC y una alternativa si OneDrive bloquea la limpieza de target.
En [informes](informes/) se conserva la copia de la ejecución verificada.
