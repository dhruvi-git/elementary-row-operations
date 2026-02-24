# 🧮 Elementary Row Operations (RREF)

This project implements **Elementary Row Operations** to transform a matrix into its **Reduced Row Echelon Form (RREF)**.

It includes:

* ☕ A **Java console application**
* 🌐 A simple **HTML-based RREF visualizer**

---

## 📁 Project Structure

```
elementary-row-operations/
│
├── java/
│   └── src/
│       ├── ElementaryRowOperations.java
│       ├── Main.java
│       ├── java.iml
│       └── rref.html
│
├── out/               # Compiled Java output
└── .idea/             # IntelliJ project configuration
```

---

## 💻 Java Console Application

### Files

* `ElementaryRowOperations.java`
  Contains methods for:

  * Printing a matrix
  * Swapping rows
  * Multiplying a row by a scalar
  * Adding a multiple of one row to another
  * Converting a matrix to RREF

* `Main.java`
  Handles user input and runs the program.

---

### ▶ How to Run (Java)

1. Navigate to the source folder:

```bash
cd java/src
```

2. Compile the files:

```bash
javac Main.java ElementaryRowOperations.java
```

3. Run the program:

```bash
java Main
```

4. Enter:

   * Number of rows
   * Number of columns
   * Matrix values row by row

The program will display:

* The original matrix
* Each elementary row operation performed
* The final Reduced Row Echelon Form

---

## 🌐 HTML RREF Visualizer

### File

* `rref.html`

### ▶ How to Use

1. Open `rref.html` in a web browser.
2. Enter matrix values:

   * Rows separated by new lines
   * Values separated by spaces
3. Click **Compute RREF**
4. View step-by-step transformations and the final RREF matrix.

No installation required.

---

## 🧠 Concepts Implemented

* Row swapping
* Row scaling
* Row replacement
* Pivot normalization
* Gaussian elimination
* Reduced Row Echelon Form (RREF)

---

## 🛠 Technologies Used

* Java
* HTML
* CSS
* JavaScript

---

## 🎯 Purpose

This project was built to practice:

* Linear algebra concept - matrix manipulation
* Understanding elementary row operations
* Implementing the RREF algorithm from scratch
* Building both console-based and browser-based implementations

---

## 📌 Notes

* `.idea` contains IntelliJ configuration files.
* `out` contains compiled `.class` files.
* No external libraries are used.
