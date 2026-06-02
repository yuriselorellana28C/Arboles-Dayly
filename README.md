# Tarea: Árbol Binario de Búsqueda (BST) en Java

## Datos del estudiante

**Nombre:** Dayly Yurisell Orellana Orellana  
**Carné:** 0905-22-9918  
**Curso:** Programación 3  
**Catedrático:** Walter Cordova  
**Tema:** Estructuras de datos no lineales — Árboles  
**Modalidad:** Individual  

---

## Descripción del proyecto

Este proyecto implementa un Árbol Binario de Búsqueda, también conocido como BST. Un BST es una estructura de datos no lineal donde cada nodo puede tener un hijo izquierdo y un hijo derecho.

La regla principal de un BST es que los valores menores se colocan en el lado izquierdo y los valores mayores se colocan en el lado derecho. Esto permite realizar operaciones como inserción, búsqueda, eliminación, recorridos, conteo de nodos, validación del árbol y otras funciones importantes.

El proyecto fue desarrollado en Java usando Maven y sin utilizar `java.util` ni librerías externas para la estructura del árbol.

---

## Estructura del proyecto

```text
arboles/
├── pom.xml
└── src/main/java/umg/edu/progra/arboles/
    ├── Nodo.java
    ├── ArbolBinarioBusqueda.java
    └── Principal.java
```

### Archivos principales

- `Nodo.java`: representa cada nodo del árbol, con su dato, hijo izquierdo e hijo derecho.
- `ArbolBinarioBusqueda.java`: contiene la lógica principal del árbol, como insertar, buscar, eliminar, recorrer y resolver los problemas solicitados.
- `Principal.java`: contiene las pruebas de ejecución para demostrar que cada método funciona correctamente.

---

## Cómo compilar el proyecto

Desde la carpeta principal del proyecto se ejecuta el siguiente comando:

```bash
mvn compile
```

---

## Cómo ejecutar el proyecto

Después de compilar, se puede ejecutar con:

```bash
java -cp target/classes umg.edu.progra.arboles.Principal
```

También puede ejecutarse desde Eclipse haciendo clic derecho sobre `Principal.java` y seleccionando:

```text
Run As > Java Application
```

---

## Problemas resueltos

## Problema 1: contarNodos()

Este método cuenta la cantidad total de nodos del árbol usando recursividad.

No utiliza el campo `tamanio`, sino que recorre el árbol desde la raíz y suma cada nodo encontrado.

Ejemplo de salida:

```text
Tamanio usando tamanio(): 8
Total de nodos recursivo: 8
```

---

## Problema 2: esBalanceado()

Este método verifica si el árbol está balanceado.

Un árbol está balanceado cuando, para cada nodo, la diferencia entre la altura del subárbol izquierdo y la altura del subárbol derecho no es mayor que 1.

Ejemplo de salida:

```text
Arbol principal balanceado?: true
Arbol desbalanceado con 1,2,3,4,5 balanceado?: false
```

---

## Problema 3: esBSTValido()

Este método valida que el árbol cumpla la propiedad de un Árbol Binario de Búsqueda.

La propiedad indica que los valores menores deben estar en el lado izquierdo y los valores mayores en el lado derecho.

Para validar el árbol se usa recursividad con rangos mínimos y máximos permitidos.

Ejemplo de salida:

```text
Arbol principal es BST valido?: true
Arbol roto es BST valido?: false
```

---

## Problema 4: ancestroComunMasBajo()

Este método obtiene el ancestro común más bajo entre dos valores del árbol.

El ancestro común más bajo es el nodo más cercano que tiene a ambos valores como descendientes.

Ejemplo de salida:

```text
LCA de 10 y 40: 30
LCA de 10 y 80: 50
LCA de 60 y 80: 70
LCA de 10 y 99: Uno o ambos valores no existen en el arbol
```

---

## Problema 5: invertir()

Este método invierte el árbol, intercambiando el hijo izquierdo y el hijo derecho de cada nodo.

Antes de invertir, el recorrido `InOrden` aparece ordenado de menor a mayor. Después de invertir, el recorrido aparece en orden contrario.

Ejemplo de salida:

```text
InOrden antes de invertir: 10 20 30 40 50 60 70 80
InOrden despues de invertir: 80 70 60 50 40 30 20 10
```

---

## Ejemplo general del árbol utilizado

El árbol principal utilizado para las pruebas fue:

```text
        50
       /  \
     30    70
    /  \   / \
  20   40 60 80
 /
10
```

Este árbol permite probar recorridos, balanceo, validación BST, ancestro común más bajo e inversión.

---

## Recorridos implementados

El proyecto también incluye recorridos del árbol:

- `inOrden()`: recorre primero el lado izquierdo, luego la raíz y después el lado derecho.
- `preOrden()`: recorre primero la raíz, luego el lado izquierdo y después el lado derecho.
- `postOrden()`: recorre primero los hijos y al final la raíz.
- `recorridoPorNiveles()`: recorre el árbol nivel por nivel usando una cola manual.

Ejemplo de recorridos:

```text
InOrden: 10 20 30 40 50 60 70 80
PreOrden: 50 30 20 10 40 70 60 80
PostOrden: 10 20 40 30 60 80 70 50
Por niveles: 50 30 70 20 40 60 80 10
```

---

## Conclusión

Con esta tarea se practicó el uso de árboles binarios de búsqueda en Java. Se reforzó la recursividad, la validación de estructuras no lineales, los recorridos de árboles, el balanceo, el ancestro común más bajo y la inversión de un árbol.

Además, se cumplió con la regla de no usar `java.util` ni librerías externas, implementando la lógica de manera manual.
