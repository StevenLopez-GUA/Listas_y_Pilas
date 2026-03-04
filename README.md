

# Implementación de Estructuras de Datos en Java

## Descripción

Este proyecto implementa desde cero tres estructuras de datos fundamentales utilizando **Java y nodos genéricos**:

* Lista Enlazada Simple
* Lista Doblemente Enlazada
* Pila (Stack)

El objetivo del proyecto es comprender el **manejo de referencias entre nodos**, las **invariantes de las estructuras (cabeza y cola)** y la **complejidad temporal de las operaciones (Big-O)**.

No se utilizan estructuras internas de Java como `java.util.LinkedList` para la implementación.

---

# Estructuras implementadas

## 1. Nodo Genérico

Clase base utilizada por las estructuras enlazadas.

### Campos

* `T dato`
* `Nodo<T> siguiente`

### Constructor

```
Nodo(T dato)
```

Permite almacenar cualquier tipo de dato mediante **genéricos**.

---

# Lista Enlazada Simple

Clase: `ListaSimple<T>`

Mantiene referencia a:

* `cabeza`
* `cola`
* `size`

### Métodos implementados

| Método                   | Descripción                           |
| ------------------------ | ------------------------------------- |
| `agregarInicio(T valor)` | Inserta un nodo al inicio de la lista |
| `agregarFinal(T valor)`  | Inserta un nodo al final              |
| `removerInicio()`        | Elimina el primer nodo                |
| `buscarValor(T valor)`   | Busca un valor dentro de la lista     |
| `size()`                 | Retorna el tamaño                     |
| `imprimir()`             | Muestra la lista en formato visual    |

### Ejemplo de salida

```
[5 -> 10 -> 20]
```

### Complejidad

| Operación      | Complejidad |
| -------------- | ----------- |
| Agregar inicio | O(1)        |
| Agregar final  | O(1)        |
| Remover inicio | O(1)        |
| Buscar         | O(n)        |

---

# Lista Doblemente Enlazada

Clase: `DobleLista<T>`

Utiliza la clase `NodoDoble<T>`.

Cada nodo contiene:

```
NodoDoble<T> anterior
NodoDoble<T> siguiente
```

Esto permite recorrer la lista **en ambas direcciones**.

### Métodos implementados

| Método                   | Descripción                |
| ------------------------ | -------------------------- |
| `agregarInicio(T valor)` | Inserta nodo al inicio     |
| `agregarFinal(T valor)`  | Inserta nodo al final      |
| `removerFinal()`         | Elimina el último nodo     |
| `size()`                 | Retorna tamaño             |
| `imprimir()`             | Representación de la lista |

### Ejemplo de salida

```
[Z <-> A <-> B]
```

### Complejidad

| Operación      | Complejidad |
| -------------- | ----------- |
| Agregar inicio | O(1)        |
| Agregar final  | O(1)        |
| Remover final  | O(1)        |

---

# Pila (Stack)

Clase: `Pila<T>`

Implementada usando nodos enlazados.

Principio **LIFO** (Last In First Out).

### Métodos implementados

| Método          | Descripción                               |
| --------------- | ----------------------------------------- |
| `push(T valor)` | Inserta elemento en la pila               |
| `pop()`         | Elimina y retorna el elemento superior    |
| `peek()`        | Retorna el elemento superior sin eliminar |
| `isEmpty()`     | Verifica si la pila está vacía            |
| `size()`        | Retorna tamaño                            |
| `imprimir()`    | Muestra la pila                           |

### Ejemplo

```
push(1)
push(2)
push(3)

peek() -> 3
pop() -> 3
pop() -> 2
```

### Complejidad

| Operación | Complejidad |
| --------- | ----------- |
| Push      | O(1)        |
| Pop       | O(1)        |
| Peek      | O(1)        |

---

# Manejo de Excepciones

Las estructuras lanzan excepciones controladas cuando se realizan operaciones inválidas.

Ejemplos:

```
removerInicio() en lista vacía
pop() en pila vacía
removerFinal() en lista doble vacía
```

Ejemplo de error:

```
IllegalStateException: Pila está vacía. No se puede pop().
```

---

# Casos de prueba

Los casos de prueba se ejecutan desde la clase `Main`.

### Lista Simple

```
agregarInicio(10)
agregarInicio(5)

[5 -> 10]

agregarFinal(20)

[5 -> 10 -> 20]

buscarValor(10) -> true
buscarValor(99) -> false
```

---

### Lista Doble

```
agregarFinal("A")
agregarFinal("B")
agregarInicio("Z")

[Z <-> A <-> B]

removerFinal()

[Z <-> A]
```

---

### Pila

```
push(1)
push(2)
push(3)

peek() -> 3
pop() -> 3
pop() -> 2
```

---

# Autor

Proyecto realizado para el curso de **Programacion III**.

Estudiante: **Steven López**
