# Assignment 1: Petri Lab

## 1. What the Program Does
This Java program simulates a colony of microbes living inside a Petri dish over discrete time steps called ticks. Each `Microbe` protects its internal state against invalid inputs while tracking its species, size, generation, and energy. During each tick, living microbes consume energy based on their size, divide into a new generation when their energy reaches at least 80, and die if their energy drops to zero. The `PetriDish` manages the colony in a fixed size array, handles feeding, removes dead microbes without leaving gaps, and prints colony statistics.

## 2. How to Compile and Run
Open a terminal in the root folder (`assignment1-petri-lab`) and run:

javac -d out src/*.java
java -cp out Main
java -cp out PetriTests

## 3. Reflection
* **Why is there no setter for `species`, `energy`, and `generation`?**
  A microbe's `species` is permanent after creation, while `energy` and `generation` must only change through biological actions (`eat()`, `live()`, and `divide()`) to protect the simulation rules.
* **Why does `tick()` save `before`, even though a daughter (`energy <= 50`) could not divide in its first tick anyway?**
  Saving `before` separates existing microbes from newborns placed at indexes `>= before` so daughters are never processed during the same tick they are created.
* **One bug I met and how I fixed it:**
  Adding `energy + food` directly in `eat()` caused an integer overflow for huge values like `Integer.MAX_VALUE`, so I fixed it by checking `if (food > 100 - energy)` before adding.
