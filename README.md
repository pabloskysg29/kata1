
# Kata 1 - Ingeniería de Software 2

## Objetivo
Familiarización con IntelliJ IDEA, Java, Git y GitHub mediante
un microproyecto que representa una persona y calcula su edad.

## Tecnologías
- Java 26
- Maven
- IntelliJ IDEA
- Git y GitHub

## Estructura
- `Person.java`: atributos, constructor, getters y cálculo de edad.
- `Main.java`: creación y visualización de objetos Person.
- `pom.xml`: configuración del proyecto Maven.

Paquete principal: `software.ulpgc.katas`.

## Ejecución
1. Abrir el proyecto Maven en IntelliJ IDEA.
2. Configurar el JDK 26.
3. Abrir Main.java.
4. Ejecutar el método main.

Para compilar con Maven:
`mvn clean compile`

## Atajos utilizados
- Cmd + N: generar código.
- Cmd + Option + L: formatear.
- Control + R: ejecutar.
- Control + D: depurar.
- Cmd + F8: breakpoint.
- Shift + F6: renombrar.
- Cmd + K: commit.

## Git
El desarrollo se realiza en develop y la versión final
se integra en main. Ambas ramas se publican en GitHub.

## Verificación
Se comprueba la ejecución de Main, el cálculo de edad
y el caso de una persona nacida hoy.
Se utilizan breakpoints en el constructor y en age().
También se verifica la compilación desde un clon limpio.

## Repeticiones
Se ha realizado una implementación de la kata,
sin repeticiones adicionales.

## Vídeo explicativo
https://youtu.be/Mxso_7ZzvjE

## Autor

Pablo Santana González

Universidad de Las Palmas de Gran Canaria
