# Ejercicio 8 - JavaFX

## Descripción

Este proyecto corresponde al ejercicio 8 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear una interfaz gráfica que contenga una etiqueta, un campo de texto y un botón.

Cuando el usuario escribe un texto en el campo y pulsa el botón, el texto introducido se muestra en la etiqueta.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- IntelliJ IDEA

## Funcionamiento

La aplicación muestra una ventana con tres elementos principales:

- Una etiqueta inicial.
- Un campo de texto donde el usuario puede escribir.
- Un botón para mostrar el texto escrito.

Al pulsar el botón, el programa recoge el texto del campo mediante `getText()` y lo muestra en la etiqueta mediante `setText()`.

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: ventana principal de la aplicación.
- `Scene`: contenido visual de la ventana.
- `Label`: control utilizado para mostrar texto.
- `TextField`: campo de texto donde el usuario puede escribir.
- `Button`: botón que ejecuta una acción.
- `setOnAction`: método utilizado para controlar el evento del botón.
- `getText`: método que obtiene el texto escrito en el campo.
- `setText`: método que cambia el texto de la etiqueta.
- `VBox`: layout que organiza los elementos en vertical.

## Estructura del proyecto

```text
Ejercicio08_JavaFX
 ├── pom.xml
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
