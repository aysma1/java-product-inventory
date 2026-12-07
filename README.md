# 🛒 Product Inventory Management (Java OOP)

A console-based inventory management application written in **Java**, developed for the **Object-Oriented Programming** course at Konya Technical University. The project grew assignment by assignment; this is its final version.

## ✨ Features
Products are loaded from a tab-separated file (`Urun.txt`) and grouped into five categories: **Beverages, Condiments, Confections, Dairy Products, Cereals**.

From the menu you can:
- Apply a price increase to products with high stock, or a discount to products with low stock
- Show details of the most expensive beverage or dairy product
- Change the stock or unit weight of a selected product
- Add stock to a selected product

## 🏗️ OOP Concepts Used
- **Inheritance:** All categories extend a common `Urun_2346` (Product) base class
- **Interfaces:** `IUrun_2346` defines shared operations such as showing details and changing stock
- **Polymorphism:** Each category implements the interface methods in its own way
- **Encapsulation:** Product fields are accessed through methods
- **File I/O:** Products are read with `BufferedReader` and stored in `ArrayList`s

## ▶️ Run
```bash
javac -encoding UTF-8 -d bin src/paket/*.java
java -cp bin paket.main_2346
```
Run the commands from the project root so the program can find `Urun.txt`.

## 👩‍💻 Author
Ayşe Melek Acar – [GitHub](https://github.com/aysma1) · [LinkedIn](https://www.linkedin.com/in/ayşe-melek-acar-97457232b)
