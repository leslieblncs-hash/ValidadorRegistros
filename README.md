# Validador de Registros de Estudiantes

## Descripción
Programa desarrollado en Java para registrar y validar información de estudiantes mediante tipos de datos, clases, objetos y arreglos.

## Flujo del programa
1. Se inicia el programa desde Main.
2. Se crean cinco estudiantes.
3. Se revisan sus datos.
4. Se guardan los registros válidos.
5. Se rechazan los registros incorrectos.
6. Se muestran los resultados.

## Tipos de datos

| Tipo | Memoria | Rango |
|---|---|---|
| int | 4 bytes | -2,147,483,648 a 2,147,483,647 |
| double | 8 bytes | ±1.7 × 10³⁰⁸ aprox. |
| boolean | No definido | true o false |
| char | 2 bytes | 0 a 65,535 |
| String | Variable | Depende del texto |

## Reglas de validación
- Matrícula mayor que cero.
- Nombre no vacío.
- Edad entre 15 y 100 años.
- Promedio entre 0 y 10.
- Grupo A, B o C.

## Casos de prueba

| Nombre | Promedio | Grupo | Resultado |
|---|---|---|---|
| Carlos | 9.5 | A | Válido |
| Leslie | 8.7 | B | Válido |
| Jorge | 7.5 | C | Válido |
| Efren | 11.0 | A | Inválido |
| Ivan | 9.0 | D | Inválido |

## Cómo ejecutar
El programa se ejecuta desde IntelliJ IDEA abriendo la clase Main.java. Al presionar Run, se crean cinco registros de estudiantes y se comprueba automáticamente si sus datos son correctos. Los resultados aparecen en la consola, indicando cuáles fueron aceptados y cuáles rechazados.

## Resultados esperados
El programa acepta tres estudiantes (Carlos, Leslie y Jorge) y rechaza dos (Efren e Ivan) porque no cumplen las reglas de validación.

## Propiedades de los algoritmos
- Precisión: instrucciones claras y definidas.
- Finitud: los ciclos terminan al recorrer los registros.
- Entrada y salida: recibe información y muestra los resultados.

## Conclusión
El proyecto permite aplicar los tipos de datos y estructuras de datos en Java, utilizando arreglos y validaciones para organizar información correctamente.
