# 🦖  Examen UT7 — Parque Jurásico

## Introducción

El objetivo es completar una simulación de un parque jurásico. Para ello, se te proporciona un proyecto Maven con una serie de clases semi-implementadas y un diagrama UML (`doc/uml/JurasicPark.puml`) que deberás seguir para completar la jerarquía de clases y la lógica del programa.

![JurasicPark.png](doc/uml/JurasicPark.png)

El proyecto ya contiene "TODOs" en el código que te guiarán sobre las tareas específicas a realizar en cada fichero.

### La clase `Parque.java`

La clase `Parque.java` tiene todos los métodos necesarios para gestionar el Parque jurásico.

#### Atributos de  `Parque.java` a tener en cuenta
  -   `dinosaurios`: Una lista (`List<Dinosaurio>`) que almacena todos los dinosaurios vivos en el parque.
  -   `NOMBRES` y `APELATIVOS`: Arrays de `String` con nombres y apodos para generar dinosaurios aleatorios.

#### Métodos de `Parque.java` a tener en cuenta
  -   `repoblarParque(int cantidad)`: Vacía el parque y lo llena con una cantidad determinada de dinosaurios de especies aleatorias. **Aquí tendrás que intervenir en la Parte 5**.
  -   `simularDia()`: Es el corazón de la simulación. Mezcla aleatoriamente la lista de dinosaurios y los empareja para que interactúen. Dependiendo del resultado de la interacción (`dino1.interactuar(dino2)`), un dinosaurio puede morir (es eliminado de la lista), nacer una cría (es añadida a la lista) o no pasar nada.
  -   `listarDinosaurios()`: Muestra por consola todos los dinosaurios que hay actualmente en el parque.
  -   `listarDinosauriosPorNombre()`, `listarDinosauriosPorVelocidad()`, `listarDinosauriosPorEspecie()`: Métodos que, una vez implementados, ordenarán la lista de dinosaurios según diferentes criterios antes de mostrarlos. **Aquí tendrás que intervenir en la Parte 4**.

El resto de la lógica se encuentra en la clase `ParqueApp`, que gestiona el menú de la aplicación y llama a los métodos de `Parque`.

---

## Parte 1: Clases Base (Dinosaurio, Depredador, Herbivoro)

En esta primera parte, deberás establecer la base de la jerarquía de herencia.

1.  **Clase `Dinosaurio`**:
  -   Conviértela en una clase `abstracta`.
  -   Asegúrate de que métodos deben ser abstractos y cuales no.
  -   Completa el resto de métodos según el UML y los `TODO`s.

2.  **Clase `Depredador`**:
  -   Aplica la herencia correspondiente en función del UML.
  -   Conviértela en una clase `abstracta`.
  -   Implementa el constructor correctamente.
  -   Implementa la lógica de los métodos `acechar(Dinosaurio presa)` e `interactuar(Dinosaurio dinosaurio)` siguiendo las instrucciones de los comentarios `TODO`.

3.  **Clase `Herbivoro`**:
  -   Aplica la herencia correspondiente en función del UML.
  -   Conviértela en una clase `abstracta`.
  -   Implementa el constructor correctamente.
  -   Implementa la lógica de los métodos `huir(Dinosaurio depredador)` e `interactuar(Dinosaurio dinosaurio)` según el UML y los `TODO`s.

---

## Parte 2: Tipos de Dinosaurios (Interfaces)

Ahora definirás las capacidades de movimiento de los dinosaurios a través de interfaces.

1.  **Modifica la clase `Acuatico`** para que sea una interfaz con el método `nadar()`.
2.  **Modifica la clase `Terrestre`** para que sea una interfaz con el método `caminar()`.
3.  **Modifica la clase `Volador`** para que sea una interfaz con el método `volar()`.

---

## Parte 3: Especies de Dinosaurios

Es el momento de crear las clases concretas para cada especie de dinosaurio. Para cada una de las siguientes clases (`TRex`, `Spinosaurus`, `Pterodactilo`, `Triceratops`, `Plesiosaurus`, `Tapejarido`):

1.  **Herencia**: Haz que herede de la clase base correcta según el diagrama UML.
2.  **Interfaces**: Implementa las interfaces de tipo correspondientes según el diagrama UML.
3.  **Constructor**: Implementa el constructor correctamente.
4.  **Métodos**: Implementa todos los métodos heredados en función del UML.

---

## Parte 4: Sistemas de Ordenación

En esta parte, implementarás la lógica para ordenar la lista de dinosaurios del parque.

1.  **Clase `ComparadorPorVelocidad`**:
  -   Haz que implemente `Comparator<Dinosaurio>`.
  -   Implementa el método `compare()` para que ordene los dinosaurios de mayor a menor velocidad.

2.  **Clase `ComparadorPorEspecie`**:
  -   Haz que implemente `Comparator<Dinosaurio>`.
  -   Implementa el método `compare()` para que ordene los dinosaurios por el nombre de su especie (es decir, el nombre de su clase).

3.  **Clase `Dinosaurio`**:
  -   Implementa la interfaz `Comparable<Dinosaurio>` para que los dinosaurios puedan ordenarse por su nombre completo (nombre + apelativo).
 
4. **Clase `Parque`**:
  -   Completa los métodos `listarDinosauriosPorNombre()`, `listarDinosauriosPorVelocidad()` y `listarDinosauriosPorEspecie()`.
  -   En cada método, deberás ordenar la lista `dinosaurios` utilizando el criterio adecuado antes de llamar a `listarDinosaurios()`.

---

## Parte 5: ¡A poblar el parque!

El último paso es activar la creación de dinosaurios y probar que todo funciona.

1.  **Ve a la clase `Parque.java`**.
2.  **Busca el método `repoblarParque(int cantidad)`**.
3.  **Descomenta el bloque `switch`** que se encuentra dentro del bucle `for`.

Una vez descomentado, ejecuta la clase `ParqueApp` y prueba todas las opciones del menú para verificar que la simulación, la repoblación y los diferentes listados funcionan correctamente.

**¡Mucha suerte!**