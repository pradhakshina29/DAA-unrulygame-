# DAA-unrulygame-


Here’s a **more technical, polished, GitHub-ready README.md version** for your DAA repository 👇
(This version sounds more advanced and structured — good for impressing seniors 👩‍💻✨)

---

# 🎮 Unruly Game Solver

### Design and Analysis of Algorithms (DAA) Project

---

## 📌 Abstract

This project presents a computational model of the **Unruly Puzzle (Binary Puzzle)** using classical **Design and Analysis of Algorithms (DAA)** techniques.
The puzzle is formulated as a **constraint satisfaction problem (CSP)** on an `N × N` binary grid.

The implementation leverages:

* Graph Modeling of Grid Structures
* Breadth First Search (BFS)
* Divide and Conquer based Validation
* Backtracking for Solution Construction
* Time and Space Complexity Analysis

---

## 🧩 Problem Definition

Given an `N × N` grid, each cell must be assigned either:

* `0`
* `1`

Subject to the following constraints:

1. **Balance Constraint**
   Each row and column must contain exactly `N/2` zeros and `N/2` ones.

2. **Adjacency Constraint**
   No three consecutive identical values may appear horizontally or vertically.

3. **Uniqueness Constraint**
   All rows must be unique.
   All columns must be unique.

This transforms the puzzle into a **constraint validation + search problem**.

---

## 🏗️ System Architecture

### 1️⃣ Grid → Graph Transformation

The 2D board is modeled as an **undirected graph**:

* Each cell `(i, j)` is treated as a vertex.
* Edges exist between orthogonally adjacent cells:

  * Up
  * Down
  * Left
  * Right

### Representation:

* **Adjacency List**
* Key format: `"row,column"`

This choice ensures:

* Efficient storage for sparse grid graphs.
* O(V + E) traversal complexity.

---

## 🔎 Connected Component Detection using BFS

We apply **Breadth First Search (BFS)** to:

* Identify connected components of identical values.
* Validate structural constraints.
* Traverse grid layers efficiently.

### Why BFS over DFS?

| BFS                              | DFS                        |
| -------------------------------- | -------------------------- |
| Iterative                        | Recursive (stack overhead) |
| Better for level-order traversal | Deep path exploration      |
| Controlled memory usage          | Risk of stack overflow     |

Time Complexity:

* **O(V + E)**
* For grid graph → **O(N²)**

---

## 🧠 Divide and Conquer Strategy (Board Validation)

Board validation is implemented using a **Divide and Conquer paradigm**.

### Divide Phase:

* Independently validate:

  * Row constraints
  * Column constraints
  * Adjacency constraints

### Conquer Phase:

* Combine validation results
* Return true only if all subproblems satisfy constraints

Conceptual Recursive Model:

This modular separation improves:

* Code maintainability
* Logical clarity
* Testing granularity

---

## 🔁 Backtracking Search (For Solver Version)

For incomplete boards:

1. Select next empty cell
2. Try assigning {0,1}
3. Validate constraints
4. If invalid → Backtrack
5. Continue until solution found

This ensures completeness of solution search.

Worst-case Time Complexity:

* **O(2^(N²))**
  (Exponential in nature as expected in CSP problems)

Pruning via constraint validation significantly reduces practical runtime.

---

## ⏱️ Complexity Analysis

Let `N` be board dimension.

| Operation                 | Complexity |
| ------------------------- | ---------- |
| Graph Construction        | O(N²)      |
| BFS Traversal             | O(N²)      |
| Row/Column Validation     | O(N²)      |
| Overall Validation        | O(N²)      |
| Backtracking (Worst Case) | O(2^(N²))  |

Space Complexity:

* Adjacency List → O(N²)
* BFS Queue → O(N²)

---

## 🎯 Key Insights

* Grid-based puzzles can be transformed into graph problems.
* BFS efficiently analyzes connected components in 2D grids.
* Divide and Conquer improves clarity in constraint validation.
* CSP problems naturally exhibit exponential worst-case complexity.
* Early pruning significantly optimizes backtracking performance.

---

## 🚀 Future Improvements

* Heuristic-based variable ordering (MRV heuristic)
* Constraint Propagation
* Bitmask optimization for row/column validation
* Parallelized validation checks
