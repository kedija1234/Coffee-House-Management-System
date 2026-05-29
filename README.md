# ☕ Coffee House Management System

A Java-based Coffee House Management System built with core Object-Oriented Programming concepts.
This project was developed to manage customers, buna makers, orders, receipts, and daily earnings
for a real Ethiopian coffee house.

---

## 📋 Table of Contents

- [About the Project](#about-the-project)
- [OOP Concepts Used](#oop-concepts-used)
- [Project Structure](#project-structure)
- [Features](#features)
- [How to Run](#how-to-run)
- [How to Use](#how-to-use)
- [CI/CD Pipeline](#cicd-pipeline)
- [Tests](#tests)

---

## 📖 About the Project

This project simulates a real Ethiopian Coffee House (Buna House) management system.
It allows the owner to register staff and customers, place and track orders,
print receipts, view daily earnings, and search for people — all from a simple terminal menu.

---

## 🧠 OOP Concepts Used

| Concept | Where It Is Used |
|---|---|
| **Class & Object** | `Human`, `BunaMaker`, `Customer`, `Order` |
| **Inheritance** | `BunaMaker` and `Customer` extend `Human` |
| **Abstraction** | `Human` is an abstract class with `printMereja()` and `abstract printInformation()` |
| **Encapsulation** | All fields are private with getters and setters |
| **Polymorphism** | `ArrayList<Human>` stores both `BunaMaker` and `Customer` objects |
| **Interface** | `Coffee` interface implemented by `BunaMaker` |
| **Method Overriding** | `printInformation()` overridden in `BunaMaker` and `Customer` |

---

## 📁 Project Structure

```
Coffee House Management System/
├── .github/
│   └── workflows/
│       └── pr-review.yml    ← CI/CD pipeline
├── Human.java               ← Abstract base class
├── BunaMaker.java           ← Extends Human, implements Coffee
├── Customer.java            ← Extends Human
├── Order.java               ← Connects Customer and BunaMaker
├── BunaManager.java         ← Manages all people and orders
├── Coffee.java              ← Interface
├── BunaHouseTest.java       ← Test file
├── Main.java                ← Entry point
└── README.md
```

---

## ✨ Features

- ✅ Register BunaMakers with their coffee skill
- ✅ Register Customers with their favorite coffee
- ✅ Place orders connecting customers to buna makers
- ✅ Mark orders as ready when coffee is prepared
- ✅ Print customer receipts
- ✅ Search any person by name
- ✅ View daily earnings in ETB
- ✅ View full stats (total customers, makers, orders)
- ✅ Automated PR review pipeline with GitHub Actions

---

## ▶️ How to Run

### Requirements
- Java 17 or higher
- VS Code with Extension Pack for Java

### Steps

**1. Clone the repository:**
```bash
git clone https://github.com/kedija1234/Coffee-House-Management-System.git
```

**2. Navigate to the folder:**
```bash
cd Coffee-House-Management-System
```

**3. Compile all files:**
```bash
javac *.java
```

**4. Run the program:**
```bash
java Main
```

---

## 📖 How to Use

When the program starts you will see this menu:

```
===  Buna House MENU ===
1.  Register BunaMaker
2.  Register Customer
3.  Show All People
4.  Place Order
5.  Show All Orders
6.  Mark Order as Ready
7.  Search Person by Name
8.  Show Stats
9.  Exit
10. Show Daily Earnings
11. Print Customer Receipt
```

### Example Workflow:

**Step 1 — Register a BunaMaker (option 1):**
```
Enter name: Abebe
Enter age: 25
Enter Buna house name: Tomoca
Enter coffee skill: Macchiato
```

**Step 2 — Register a Customer (option 2):**
```
Enter name: Tigist
Enter age: 22
Enter Buna house name: Tomoca
Enter favorite coffee: Habesha Buna
```

**Step 3 — Place an Order (option 4):**
```
Enter customer name: Tigist
Enter BunaMaker name: Abebe
Enter coffee type: Macchiato
Enter price (ETB): 35
```

**Step 4 — Print Receipt (option 11):**
```
Enter customer name: Tigist

================================
       BUNA HOUSE RECEIPT
================================
Customer  : Tigist
BunaMaker : Abebe
Coffee    : Macchiato
Price     : 35.0 ETB
Status    : Pending
--------------------------------
  Thank you for visiting us!
     Betam ameseginalehu! ☕
================================
```

---

## ⚙️ CI/CD Pipeline

This project uses **GitHub Actions** to automatically review every Pull Request.

### Pipeline Jobs:

| Job | What it does | Fails if |
|---|---|---|
| **Compile** | Compiles all Java files | Any syntax error exists |
| **Test** | Runs all 8 test cases | Any test fails |
| **Code Quality** | Checks files exist and have content | Any file is missing |
| **Report** | Shows final summary | Any previous job failed |

### How to trigger the pipeline:
1. Create a new branch
2. Make a change
3. Push the branch
4. Open a Pull Request on GitHub
5. Pipeline runs automatically

---

## 🧪 Tests

The project includes 8 automated tests in `BunaHouseTest.java`:

| Test | What it checks |
|---|---|
| `testCustomerCreation` | Customer is created with correct fields |
| `testBunaMakerCreation` | BunaMaker is created with correct fields |
| `testOrderCreation` | Order stores correct customer, maker, coffee and price |
| `testOrderStatus` | Order starts as Pending and changes to Ready |
| `testBunaManagerStats` | BunaManager accepts customers and makers |
| `testInvalidAge` | Age under 18 is rejected |
| `testEmptyManager` | Empty manager does not crash |
| `testPlaceOrder` | placeOrder works without crash |

### Run tests manually:
```bash
javac *.java
java BunaHouseTest
```

---

## 👨‍💻 Developer

Built by **kedija** as a beginner Java project applying all four pillars of OOP.

---

## 🇪🇹 Betam ameseginalehu! ☕
