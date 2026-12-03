# Hoja de calculo - Entrega 1

Hoja de calculo sencilla por consola. En esta entrega se puede escribir y ver el
contenido de las celdas, y guardar o cargar una hoja desde un archivo. Las
formulas se guardan como texto, todavia no se calculan.

## Casos de uso

![Casos de uso](img/casos-de-uso.png)

## Modelo de dominio

![Modelo de dominio](img/modelo-de-dominio.png)

La idea del diseno: una `Hoja` tiene muchas `Celda`s, cada celda tiene un
contenido (texto, numero, formula o error), y una formula se descompone en un
arbol de nodos para poder calcularla.

## Como esta organizado el codigo

Las clases siguen el diagrama de arriba, en tres bloques:

| Bloque | Clases | Para que sirven |
|---|---|---|
| Hojas y celdas | `Hoja`, `Celda`, `ReferenciaCelda` | Una hoja tiene muchas celdas; cada celda tiene su referencia (`B3`) y un contenido. `Hoja` tambien se carga y se guarda en un archivo. |
| Contenido de celda | `ContenidoCelda` (abstracta), `ContenidoTexto`, `ContenidoNumero`, `ContenidoFormula`, `ContenidoError` | Lo que hay dentro de una celda. |
| Formula | `Nodo` (abstracta), `NodoNumero`, `NodoOperacionBinaria`, `NodoRefCelda`, `NodoRango`, `NodoFuncion` | Las piezas del arbol en que se convertira una formula para calcularla. |


## Probarlo

```
javac *.java
java Main      # programa
java Tests     # pruebas
```

Comandos: `poner <celda> <contenido>`, `ver <celda>`, `cargar <archivo>`,
`guardar <archivo>`, `nueva`, `salir`.

## Resultados de las pruebas

![Ejecución de Tests](img/corrida-pruebas.png)

Cada linea `OK` es una prueba que compara lo que se esperaba con lo que el
programa devolvio, y solo dice `OK` si son iguales. Si alguna fallara se veria
`FALLO` con el valor obtenido y no saldria el mensaje final. Las pruebas cubren
lo que pide esta entrega: guardar el contenido tal cual (la formula `=C1+C2` se
ve sin calcular), que `b1` y `B1` sean la misma celda, que una celda vacia no
muestre nada, que `1A` y `A0` se rechacen, que cada contenido sea del tipo
correcto (texto, numero, formula) y que guardar y volver a cargar un archivo
deje la hoja igual.

Salida real de `java Tests`:

```
OK    ver formula sin evaluar
OK    minuscula
OK    celda vacia
OK    borrar celda
OK    celda invalida
OK    celda A0 invalida
OK    tipo texto
OK    tipo numero
OK    tipo formula
OK    celda guarda su referencia
OK    columna AA
OK    cargar
OK    guardar = original
OK    formula usa ',' en archivo
OK    recargar

TODAS LAS PRUEBAS PASARON
```

## Ejemplo de una ejecución

![Ejecución del programa](img/corrida-programa.png)

Como leerla: las lineas con `>` son lo que se escribe y las de abajo son la
respuesta. Es correcta porque:

- `ver A1` devuelve `=B1+2` tal cual: en esta entrega la formula se guarda como
  texto y no se calcula (por eso no sale 6).
- `ver B1` y `ver C3` devuelven el numero y el texto que se pusieron.
- `ver Z9` sale en blanco porque esa celda nunca se escribio.
- `poner 1A x` muestra `Error: Celda invalida: 1A` porque una referencia debe
  ser letras y luego numero (como `A1`).
- Despues de `nueva` la hoja esta vacia (`ver A1` en blanco), y tras `cargar`
  `hoja.txt` vuelven a salir `=B1+2` y `TOTAL`: el archivo guardo bien la hoja.

