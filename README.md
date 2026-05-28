# ADDA - Individual Assignment 3: Integer Linear Programming & Genetic Algorithms

This repository contains my personal implementation and solutions for the **Individual Assignment 3** of the course **Analysis and Design of Data and Algorithms** (*Análisis y Diseño de Datos y Algoritmos - ADDA*).

The main objective of this assignment is to model and solve complex optimization and decision-making problems using two different computational paradigms:
1. **Integer Linear Programming (ILP / PLE)**: Using mathematical models (`.lsi`) parsed and resolved via high-performance solvers (such as Gurobi or LpSolve).
2. **Genetic Algorithms (GA / AG)**: Formulating custom evolutionary representations (chromosomes, fitness functions, selection, and stop criteria) using the course's shared libraries.

---

## Tech Stack & Dependencies

The project is built on **Java 17/21** and relies on several standard and academic libraries:
*   **JGraphT**: Used for graph modeling and path optimization in Exercise 4.
*   **Gurobi**: High-performance linear programming solver.
*   **ANTLR 4**: Used under the hood to parse `.lsi` mathematical model files.
*   **Commons Math 3**: Utility library for mathematical calculations.
*   **Matplotlib4j**: Used for plotting and visualization if required.

---

## Repository Structure

The workspace is organized into modular Eclipse projects to decouple the algorithms, shared data models, and the assignment-specific code:
*   **`PI3_2526_PBase`**: The main project where the exercise solutions (`ejercicio1` to `ejercicio4`), input files (`datos_entrada/`), and ILP models (`modelos/`) are implemented.
*   **`ParteComun`**: Core utility classes, basic types, and custom stream helpers used across all projects.
*   **`Geneticos`**: The framework's genetic algorithm engine, including stop criteria and simulated annealing.
*   **`Grafos`**: Graph utilities built on top of JGraphT.
*   **`Solve`**: Integration layer that parses `.lsi` files and interfaces with Gurobi.
*   **`DatosCompartidos`**: Shared data structures between the solvers and path utilities.

---

## Assignment Description 

Práctica Individual 3 – Ejercicios PLE/AG
EJERCICIOS
1. Se desea realizar una contratación a partir de un conjunto de candidatos, para lo
cual se cuenta con un presupuesto máximo dado. Entre todos los candidatos se
debe cubrir un conjunto de cualidades deseadas. De cada candidato se conocen
sus cualidades, el sueldo mínimo que exige, y una valoración a partir de su CV
(valor entero en [1,5]). Además, existe incompatibilidad entre algunos candidatos.
Se desea determinar qué candidatos contratar de forma que se cubran las
cualidades deseadas, que la suma total de los sueldos no supere el presupuesto,
maximizando la suma de las valoraciones de los candidatos elegidos, y teniendo
en cuenta las incompatibilidades.
2. Una fábrica elabora distintos tipos de componentes. La unidad de cada tipo de
componente tarda un tiempo de producción más un tiempo manual en elaborarse.
Cada semana, el tiempo total de producción y el tiempo total de acabado manual
no deben exceder unos límites establecidos (T_prod y T_manual,
respectivamente). Finalmente, estos componentes se ensamblan para obtener
ciertos productos acabados. Cada producto está compuesto de varias unidades de
cada componente, y se venden por precios diferentes. Cada semana se pueden
vender como máximo unas determinadas unidades de cada producto. Se desea
planificar la producción semanal para maximizar los ingresos totales.
3. Se tiene un conjunto de elementos y un conjunto de contenedores. De cada
contenedor se conoce su tipo y su capacidad. De cada elemento se conocen los
tipos de contenedores en los que se puede ubicar, y su tamaño. Se desea ocupar
totalmente el mayor número de contenedores posible haciendo uso de los
elementos de los que se dispone.
4. Se tiene un grafo en el que las aristas son calles y los vértices son intersecciones
entre calles. De cada arista se conoce la duración y el esfuerzo asociados con
recorrer dicha calle a pie. De cada vértice se conoce si alberga o no un monumento
de interés, y en caso de que sí, cuál es el nombre y la relevancia de dicho
monumento (valor entero en [0,5)). Se está preparando una visita guiada por
dichos monumentos para un grupo de alumnos de primaria, en la cual el
desplazamiento entre los distintos monumentos se llevará a cabo a pie. Determine
un camino que pase por todas las intersecciones exactamente una vez y vuelva al
origen, que cumpla que:
• minimice el esfuerzo total del camino
• la duración total del trayecto sea menor o igual que ¾ de la suma total de las
duraciones de todas las calles del grafo
• deben existir al menos 2 intersecciones consecutivas que alberguen un
monumento de interés.
Debe resolver todos los ejercicios de forma eficiente. Tenga en cuenta que:
• Ejercicios 1-3: se debe resolver por PLE y por AG. Para cada problema, se
recomienda realizar la formalización del/los modelo/s para la solución por PLE
y por AG.
• Ejercicio 4: se debe resolver por AG. Se recomienda realizar la formalización
del modelo.
• En cada ejercicio:
o se leen los datos de entrada de un fichero, y se debe mostrar la salida por
pantalla.
o se debe implementar una clase para modelar las soluciones.

---

## How to Import and Run

The repository is pre-configured with Eclipse project configurations, so importing it is extremely straightforward:
1. Open **Eclipse IDE** (make sure your workspace is running on Java 17 or Java 21, as modern JVM features and modules are used).
2. Point Eclipse to this directory as your active workspace.
3. Click on the **`Import projects...`** link in your *Package Explorer* (or go to `File` ➡️ `Import...` ➡️ `General` ➡️ `Existing Projects into Workspace`).
4. Browse and select the root directory of this repository. Eclipse will automatically check all 6 projects.
5. **Ensure the option "Copy projects into workspace" is unchecked**, and then click **Finish**.
6. You can find the main entry points and test configurations inside `PI3_2526_PBase/src/tests/` to run and verify the solutions.
