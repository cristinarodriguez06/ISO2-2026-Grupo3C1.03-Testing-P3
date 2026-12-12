# Pruebas de riego del problema 3

**Casos provisionales del 11 de diciembre de 2026.** El PDF Trabajo teorico 2 contiene el enunciado, sin la solución de la pareja de teoría. Se aplicaron ET.02.00, ET.02.01 (5–9), ET.02.04 y el Tema 4 (T.04.03–05). El enunciado general de laboratorio v1.15.3 describe la entrega. No se encontró otro enunciado específico de esta fase.

## Alcance y cambios

Rama hotfix/testing-p3 desde develop (9181011). Se amplió pom.xml con Jupiter 5.11.3, Surefire y su informe 3.5.6 y JaCoCo 0.8.16. Se mantiene release 21. README.md incorpora la ejecución. Se añadieron este informe, la copia informes/, tres clases en src/test/java/es/uclm/esi/iso2 y [la tabla ejecutable](src/test/resources/casos.csv). No se tocó src/main.

Unidad y método JUnit | Casos y oráculo
---|---
dominio/CondicionesAmbientalesTest.rechazaEntradaInvalida | V1–V11, una entrada incorrecta cada vez, IllegalArgumentException
conservaDatosValidos | H/T de 0/−273.15, 1/−273.14, 99/25, 100/26 y 20/25, sin lluvia a mediodía. Los cuatro getters deben conservar los datos
dominio/ControladorRiegoTest.compruebaCaso | EU, PW, X y D del CSV. ERROR exige IllegalArgumentException en el constructor. En los demás se compara el enum devuelto con una constante de la tabla
verificaCadaUso y verificaParesDelControladorYDelConstructor | Dos pruebas estructurales del conjunto, independientes de las salidas
rechazaDatosNulos | N, recomendarRiego(null) debe lanzar IllegalArgumentException
delimitaInsolacion | Las seis horas del modelo, con resultados F,V,V,V,F,F
presentacion/MainTest.imprimeLasSeisRecomendacionesEnOrden | Texto completo de las seis líneas de Main en orden, intenso, ligero, no regar, drenaje, aplazamiento y crítico

## Modelo de entradas

En orden de generación, los valores anteriores a la columna de errores son válidos. Los números próximos son muestras con paso 1, salvo 0,01 en el cero absoluto. La hora se muestrea al minuto.

Variable | Valores válidos y técnica | Inválidos y técnica
---|---|---
H (%) | Límites 0,1,9,10,11,19,20,21,39,40,41,59,60,61,99,100 | Límites −1,101 y conjetura NaN,+∞,−∞
T (°C) | Límites −273.15,−273.14,4,5,6,24,25,26 | Límite −273.16 y conjetura NaN,+∞,−∞
P | Equivalencia SIN_LLUVIA, LLUVIA_PROXIMAS_24H, LLUVIA_INMINENTE | Conjetura null
Hora | Límites 11:59,12:00,12:01,15:59,16:00,16:01 | Conjetura null

Las muestras límite también representan las clases de equivalencia de H [0,10), [10,20), [20,40), {40}, (40,60], (60,100] y de T [−273.15,5), [5,25], (25,+∞) finita. La hora distingue antes, dentro y después de [12:00,16:00). LocalTime impide representar horas imposibles. Los double primitivos no admiten null. El objeto nulo es una prueba aparte, sin atributos combinables.

El constructor admite **21 × 12 × 4 × 7 = 7056** tuplas como llamadas. De ellas 4752 deben fallar y **16 × 8 × 3 × 6 = 2304** pueden llegar al controlador. No hay incompatibilidades adicionales entre entradas válidas. Las prioridades restringen caminos internos. D18 enfrenta lluvia inminente y sequedad extrema, D19 combina previsión no inmediata y 25 °C con riego crítico y D22 obliga a drenar incluso al sol con lluvia inminente. El oráculo sigue las prioridades del README y queda fijado en CSV sin llamar al código de producción para calcularlo.

## Each Use

Se recorre cada columna circularmente desde su primer valor (Tema 4, diap. 45). La columna mayor exige al menos 21 filas. La prueba compara por separado los conjuntos de valores de EU con el modelo declarado en Java. Resultado **44/44 valores de entrada** en 21 llamadas. Algunas entradas quedan enmascaradas por validaciones previas, de ahí V1–V11 y la comprobación adicional de pares válidos PW.

ID|H|T|P|Hora|Resultado|Justificación
---|---|---|---|---|---|---
EU1|0|-273.15|SIN_LLUVIA|11:59|NO_REGAR|Sin riego ordinario ni emergencia
EU2|1|-273.14|LLUVIA_PROXIMAS_24H|12:00|RIEGO_CRITICO|Sequedad extrema al sol
EU3|9|4|LLUVIA_INMINENTE|12:01|NO_REGAR|Lluvia inminente
EU4|10|5|null|15:59|ERROR|Entrada inválida
EU5|11|6|SIN_LLUVIA|16:00|NO_REGAR|Sin riego ordinario ni emergencia
EU6|19|24|LLUVIA_PROXIMAS_24H|16:01|NO_REGAR|Sin riego ordinario ni emergencia
EU7|20|25|LLUVIA_INMINENTE|null|ERROR|Entrada inválida
EU8|21|26|null|11:59|ERROR|Entrada inválida
EU9|39|-273.16|SIN_LLUVIA|12:00|ERROR|Entrada inválida
EU10|40|NaN|LLUVIA_PROXIMAS_24H|12:01|ERROR|Entrada inválida
EU11|41|Infinity|LLUVIA_INMINENTE|15:59|ERROR|Entrada inválida
EU12|59|-Infinity|null|16:00|ERROR|Entrada inválida
EU13|60|-273.15|SIN_LLUVIA|16:01|NO_REGAR|Sin riego ordinario ni emergencia
EU14|61|-273.14|LLUVIA_PROXIMAS_24H|null|ERROR|Entrada inválida
EU15|99|4|LLUVIA_INMINENTE|11:59|DRENAJE_EMERGENCIA|Exceso de agua y frío
EU16|100|5|null|12:00|ERROR|Entrada inválida
EU17|-1|6|SIN_LLUVIA|12:01|ERROR|Entrada inválida
EU18|101|24|LLUVIA_PROXIMAS_24H|15:59|ERROR|Entrada inválida
EU19|NaN|25|LLUVIA_INMINENTE|16:00|ERROR|Entrada inválida
EU20|Infinity|26|null|16:01|ERROR|Entrada inválida
EU21|-Infinity|-273.16|SIN_LLUVIA|null|ERROR|Entrada inválida

## Pairwise

[Tabla completa PW y X con motivos](src/test/resources/casos.csv). Las primeras 21 filas de datos son EU, las 128 siguientes son PW, las 174 siguientes X y las últimas 27 D. Cada fila se ejecuta aunque comparta entradas con otra técnica.

La diapositiva 42 enumera el producto de las dos columnas mayores y alterna la tercera. La 46 menciona otras estrategias sin fijar un pseudocódigo de cuatro columnas. Se amplió el ejemplo de manera determinista, manteniendo el producto H × T y rotando las columnas restantes. Sin PICT. Índices desde cero en el orden del modelo.

Conjunto | Índices i de H y j de T | Índice P | Índice hora | Selección
---|---|---|---|---
PW | 0–15 y 0–7 | (i+2j) mod 3 | (i+j) mod 6 | Todas, ID 8i+j+1
X | 0–20 y 0–11 | (i+j) mod 4 | (i+j) mod 7 | Solo filas con algún inválido, ID 12i+j+1, con huecos

En PW el doble desplazamiento evita sincronizar P con la hora. Las 128 filas alcanzan el mínimo impuesto por H × T. En X se conservan los pares con algún valor inválido y PW ya cubre los válidos. Se comprueba cada producto de dos columnas mediante igualdad de conjuntos de pares observados y requeridos, sin usar EU ni D. Para el constructor se cuentan argumentos suministrados aunque un rechazo temprano evite leerlos todos.

Columnas | PW observados/requeridos | PW + X observados/requeridos
---|---:|---:
H,T |128/128|252/252
H,P |48/48|84/84
H,hora |96/96|147/147
T,P |24/24|48/48
T,hora |48/48|84/84
P,hora |18/18|28/28
Total |**362/362**|**643/643**

## Decisiones y MC/DC

ID|H|T|P|Hora|Resultado|Justificación
---|---|---|---|---|---|---
D1|61|4|SIN_LLUVIA|11:59|DRENAJE_EMERGENCIA|Exceso de agua y frío
D2|60|4|SIN_LLUVIA|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D3|61|5|SIN_LLUVIA|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D4|39|26|LLUVIA_INMINENTE|11:59|NO_REGAR|Lluvia inminente
D5|40|26|LLUVIA_INMINENTE|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D6|39|26|SIN_LLUVIA|11:59|RIEGO_LIGERO|Ligero sin lluvia
D7|9|26|SIN_LLUVIA|12:00|RIEGO_CRITICO|Sequedad extrema al sol
D8|9|26|SIN_LLUVIA|11:59|RIEGO_INTENSO|Intenso sin lluvia
D9|10|26|SIN_LLUVIA|12:00|POSPONER_RIEGO|Intenso aplazado
D10|19|26|SIN_LLUVIA|11:59|RIEGO_INTENSO|Intenso sin lluvia
D11|20|26|SIN_LLUVIA|11:59|RIEGO_LIGERO|Ligero sin lluvia
D12|19|25|SIN_LLUVIA|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D13|19|26|LLUVIA_PROXIMAS_24H|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D14|41|26|SIN_LLUVIA|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D15|20|25|SIN_LLUVIA|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D16|20|26|LLUVIA_PROXIMAS_24H|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D17|20|26|SIN_LLUVIA|12:00|POSPONER_RIEGO|Ligero aplazado
D18|9|26|LLUVIA_INMINENTE|12:00|NO_REGAR|Lluvia inminente
D19|9|25|LLUVIA_PROXIMAS_24H|12:00|RIEGO_CRITICO|Sequedad extrema al sol
D20|40|26|SIN_LLUVIA|11:59|RIEGO_LIGERO|Ligero sin lluvia
D21|19|26|SIN_LLUVIA|12:00|POSPONER_RIEGO|Intenso aplazado
D22|61|4|LLUVIA_INMINENTE|12:00|DRENAJE_EMERGENCIA|Exceso de agua y frío
D23|20|26|SIN_LLUVIA|16:00|RIEGO_LIGERO|Ligero sin lluvia
D24|20|26|SIN_LLUVIA|15:59|POSPONER_RIEGO|Ligero aplazado
D25|20|26|SIN_LLUVIA|12:01|POSPONER_RIEGO|Ligero aplazado
D26|19|24|SIN_LLUVIA|11:59|NO_REGAR|Sin riego ordinario ni emergencia
D27|19|26|SIN_LLUVIA|16:01|RIEGO_INTENSO|Intenso sin lluvia

Válido B significa H=20, T=25, SIN_LLUVIA a las 12:00. V1–V11 sustituyen solo el dato indicado sobre B. En las decisiones simples basta el par V/F.

Decisión | Verdadero | Falso
---|---|---
H no finita | V3 NaN, V4 +∞, V5 −∞ | B
H fuera de rango | V1 −1, V2 101 | B
T no finita | V7 NaN, V8 +∞, V9 −∞ | B
T bajo cero absoluto | V6 −273.16 | B
P nula | V10 | B
Hora nula | V11 | B
Datos nulos | N | D1
Insolación | 12:00 | 11:59, 16:00
Drenaje | D1 | D2
Lluvia inminente con H baja | D4 | D5
Crítico | D7 | D8
Intenso | D10 | D11
Posponer intenso | D21 | D10
Ligero | D11 | D14
Posponer ligero | D17 | D11

### Independencia de las condiciones

En cada fila se compara la base con cada alternativa por orden de átomos. En AND la base es todo verdadero y se cambia un único átomo a falso. En OR la base es todo falso y se cambia uno a verdadero. Se consideran los valores lógicos derivados de las entradas. Java omite los términos posteriores al primer falso de AND o verdadero de OR. El átomo que se cambia sí se evalúa en ambos casos.

Decisión | Átomos en orden | Base | Alternativas en orden
---|---|---|---
Rango OR | H < 0, H > 100 | B | V1, V2
Insolación AND | hora ≥ 12, hora < 16 | 12:00 | 11:59, 16:00
Drenaje AND | H > 60, T < 5 | D1 | D2, D3
Lluvia AND | H < 40, P inminente | D4 | D5, D6
Crítico AND | insolación, H < 10 | D7 | D8, D9
Intenso AND | H < 20, T > 25, P sin lluvia | D10 | D11, D12, D13
Ligero AND | H ≥ 20, H ≤ 40, T > 25, P sin lluvia | D11 | inviable, D14, D15, D16

Para aislar H ≥ 20 en ligero harían falta H < 20, T > 25 y ausencia de lluvia. D10 muestra que el intenso retorna antes. En insolación también se retorna antes por aplazamiento o crítico. D12 alcanza el primer átomo falso de ligero, pero también cambia el valor lógico de T > 25 respecto a D11. No acredita independencia estricta. D4 y D5 dan ambos NO_REGAR, por caminos distintos, al cambiar la decisión de lluvia.

Resultado del análisis manual de causa única sobre los casos ejecutados, **16/17 átomos compuestos**, todos los factibles, más las ocho decisiones simples. Se cubren los dos resultados de las 15 decisiones. JaCoCo mide ramas de bytecode y no certifica MC/DC.

## Ejecución y evidencia

Maven 3.10.0 y Temurin 21.0.4 en Windows. El primer intento encontró un bloqueo de escritura en la caché Maven y después clean no pudo eliminar target/classes en OneDrive. Se ejecutaron los tres comandos en una copia temporal fuera de OneDrive, verificando byte por byte src y pom.xml. Para reproducir desde la raíz con JAVA_HOME apuntando al JDK 21, ejecutar en PowerShell lo siguiente.

~~~powershell
mvn clean test
mvn clean verify
mvn surefire-report:report-only
~~~

Si persiste el bloqueo, antes de esos comandos se puede preparar una carpeta nueva con estas instrucciones.

~~~powershell
$destino = Join-Path $env:TEMP ([guid]::NewGuid().ToString())
New-Item -ItemType Directory -Path $destino
Copy-Item src,pom.xml $destino -Recurse
Set-Location $destino
~~~

Surefire dio BUILD SUCCESS en ambas ejecuciones, **376 superadas por ejecución**, 0 fallos, 0 errores y 0 omitidas. CondicionesAmbientalesTest 16, ControladorRiegoTest 359 y MainTest 1. report-only reutilizó los XML de verify.

JaCoCo | Instrucciones | Líneas | Ramas
---|---:|---:|---:
CondicionesAmbientales |79/79|22/22|14/14
↳ constructor |67/67|18/18|14/14
↳ cada getter |3/3|1/1|—
ControladorRiego |107/107|25/25|36/36
↳ constructor |3/3|1/1|—
↳ recomendarRiego |88/88|22/22|32/32
↳ esMaximaInsolacion |16/16|2/2|4/4
TipoRecomendacion |39/39|7/7|—
PrevisionLluvia |21/21|4/4|—
Dominio |246/246|58/58|50/50
Main |107/110|20/21|—
↳ main |107/107|20/20|—
↳ constructor implícito |0/3|0/1|—
**Global** |353/356 (99,16 %)|78/79 (98,73 %)|50/50 (100 %)

El guion indica ausencia de ramas. Se superó el mínimo del 80 % incluyendo la lógica crítica. No se excluyeron clases. Main se invoca estáticamente, por lo que su constructor vacío queda sin ejecutar.

### Informes y pendientes

- Surefire genera target/surefire-reports/TEST-*.xml y resúmenes TXT, más target/reports/surefire.html. [Copia HTML](informes/surefire/surefire.html) con recursos y tres XML sin propiedades locales.
- JaCoCo genera target/site/jacoco/ con [HTML](informes/jacoco/index.html), [XML](informes/jacoco/jacoco.xml) y [CSV](informes/jacoco/jacoco.csv). Se anonimiza el equipo de la sesión en la copia. Abrir los HTML localmente conservando sus carpetas.
- No se detectaron defectos funcionales respecto al README. La cobertura por pares no garantiza todas las interacciones de orden superior. El análisis MC/DC depende del orden de las reglas.
- Pendiente cotejar identificadores, entradas, salidas y procedimiento con la solución definitiva y completar autorías con el equipo. La publicación y los enlaces de la Wiki quedan pendientes de la entrega del equipo. No se hicieron commits ni push.
