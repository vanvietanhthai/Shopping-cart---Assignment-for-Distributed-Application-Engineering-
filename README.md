# Warehouse Management System

A console-based warehouse management application written in Java 21 and built with Maven. It was developed as an assignment for the *Distributed Application Engineering* course.

The program keeps an in-memory list of products and lets you browse, search, add, remove and restock them, and calculate the monthly storage cost of each product.

## Table of Contents
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Domain Model](#domain-model)
- [Storage Cost Calculation](#storage-cost-calculation)
- [Running Tests](#running-tests)
- [Notes](#notes)
- [Author](#author)

## Features
- List all products in the warehouse
- Search a product by name
- List all products of a category
- Add a new product (name, category, unit, quantity, monthly storage price per unit, type of storage)
- Remove a product
- Add or remove a certain amount of an existing product
- Show the monthly storage cost of a product
- Input validation: invalid categories, units, storage types and numbers are rejected and asked again

## Tech Stack
- Java 21
- Maven
- [Lombok](https://projectlombok.org/) 1.18.32 (getters, setters, constructors, logging)
- JUnit 5 (Jupiter) 5.9.3 for unit tests

## Project Structure
```
.
├── pom.xml
├── Example.md                         # Example console session from the assignment description
└── src
    ├── main/java/de/mcc
    │   ├── Main.java                  # Console menu and user input handling
    │   ├── WarehouseManagementSystem.java  # Warehouse logic (add, remove, search, quantity, cost)
    │   ├── Product.java               # Product entity and monthly storage price
    │   ├── ProductCategory.java       # Enum of product categories
    │   ├── ProductUnit.java           # Enum: KG, PIECES
    │   └── TypeOfStorage.java         # Enum: NORMAL, COOLING, SAFE_STORAGE
    └── test/java
        ├── ProductTest.java
        └── WarenHouseManagementTest.java
```

## Getting Started

### Prerequisites
- JDK 21
- Maven 3.x

### Clone
```bash
git clone https://github.com/vanvietanhthai/Shopping-cart---Distributed-Application-Engineering-.git
cd Shopping-cart---Distributed-Application-Engineering-
```

### Build
```bash
mvn clean package
```

### Run
```bash
java -cp target/classes de.mcc.Main
```

You can also run `de.mcc.Main` directly from your IDE (IntelliJ IDEA: enable annotation processing so Lombok works).

## Usage
After starting the program, choose an option by typing its number:

```
1. Show all products in the warehouse
2. Search a product by name
3. Show all products of one category
4. Add one product to the warehouse system
5. Remove one product from the warehouse system
6. Add a certain amount of a product to the warehouse system
7. Remove a certain amount of a product from the warehouse system
8. Show the monthly storage price of a product
9. Exit
```

Product names are converted to upper case on input, so searching for `beton` finds the product stored as `BETON`.

When adding a product (option 4) you are asked for, in this order:
1. Name
2. Category (see below)
3. Unit: `KG` or `PIECES` (pieces must be whole numbers)
4. Quantity
5. Monthly storage price per unit
6. Type of storage: `NORMAL`, `COOLING` or `SAFE STORAGE`

Prompts and messages are written through `java.util.logging`, so they appear as log lines in the console.

## Domain Model

| Class / Enum | Description |
|--------------|-------------|
| `Product` | name, category, quantity, unit, storage price per unit, type of storage |
| `ProductCategory` | `ELEKTRONIK`, `LEBENSMITTEL`, `HAUSHALTSWAREN`, `KLEIDUNG_UND_ACCESSOIRES`, `BAUMATERIALIEN`, `GESUNDHEIT_UND_SCHOENHEIT`, `BUECHER_UND_MEDIEN`, `SPIELZEUG_UND_SPIELE`, `SPORT_UND_FREIZEIT`, `GARTEN_UND_OUTDOOR` |
| `ProductUnit` | `KG`, `PIECES` |
| `TypeOfStorage` | `NORMAL`, `COOLING`, `SAFE_STORAGE` |
| `WarehouseManagementSystem` | Holds the product list and implements all operations |

## Storage Cost Calculation
The monthly storage price of a product is:

- `NORMAL` storage: `quantity × storage price per unit`
- `COOLING` or `SAFE_STORAGE`: `quantity × storage price per unit × 1.5`

Example: 88.8 kg of fertilizer at 4.50 € per kg in `SAFE_STORAGE` costs 88.8 × 4.50 × 1.5 = 599.40 € per month.

## Running Tests
```bash
mvn test
```

The tests cover the product price calculation and the warehouse operations: adding (including duplicates, zero quantity and negative price), searching, removing, searching by category, changing quantities and monthly price.

## Notes
- Data is kept in memory only; the warehouse is empty every time the program starts.
- A product cannot be added twice (same name), with a quantity of zero or less, or with a negative storage price.
- Removing stock down to exactly zero also removes the product from the warehouse.

## Author
[vanvietanhthai](https://github.com/vanvietanhthai)
