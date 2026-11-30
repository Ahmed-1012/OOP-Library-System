# 📚 Library Lending System

A Java console-based Library Lending System developed as an Object-Oriented Programming (OOP) assignment.

The application manages a library catalog containing Books, Magazines, and DVDs, registers library members, and handles borrowing and returning operations while enforcing library rules.

## ✨ Features

### Core Features
- **Item Management:** Add Books, Magazines, and DVDs to the library catalog.
- **Member Management:** Register members with individual borrowing limits.
- **Borrowing System:** Borrow available items while enforcing borrowing limits.
- **Returning System:** Return borrowed items with ownership validation.
- **Catalog Listing:** Display all library items and their current availability.
- **Library Reports:** Display total items, currently borrowed items, borrowing members, and statistics by item type.

### Bonus Features
- **Search by Title:** Find items using full or partial titles.
- **Available Items:** Display only items that are currently available.
- **Item Statistics:** Generate item counts grouped by type.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
  - ArrayList
  - HashMap
  - HashSet
  - TreeMap
- Exception Handling

## 🧠 OOP Concepts Applied

This project demonstrates the following OOP principles:

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields with controlled access through methods |
| Inheritance | Book, Magazine, and DVD extend LibraryItem |
| Abstraction | LibraryItem is an abstract class |
| Polymorphism | Different item types share the same LibraryItem reference |
| Method Overriding | Subclasses implement their own loan periods and item types |
| Static Members | Automatic item ID generation and total item counting |
| Constructors | Object initialization and input validation |
| Exception Handling | Custom LibraryException for library rule violations |

## 📂 Project Structure

```text
OOP-Library-System/
│
└── src/
    └── main/
        └── java/
            └── com/
                └── algo/
                    └── library/
                        ├── LibraryItem.java
                        ├── Book.java
                        ├── Magazine.java
                        ├── DVD.java
                        ├── Member.java
                        ├── LibraryException.java
                        ├── Library.java
                        └── Main.java
```

## 📖 Item Loan Periods

| Item Type | Loan Period |
|---|---:|
| Book | 21 days |
| Magazine | 7 days |
| DVD | 3 days |

Each item receives an automatically generated unique ID (e.g., `ITEM-1`, `ITEM-2`).

## ⚙️ How to Run

### Requirements
- Java JDK installed.
- A terminal or Java IDE (IntelliJ IDEA, Eclipse, or VS Code).

### Compile

Open a terminal in the project root directory and execute:

```bash
javac -d out src/main/java/com/algo/library/*.java
```

### Run

```bash
java -cp out com.algo.library.Main
```

## 🖥️ Application Menu

```text
===== Library Lending System =====
1. Add Item
2. Add Member
3. Borrow Item
4. Return Item
5. List Catalog
6. Report
7. Exit
8. Search Item by Title
9. Show Available Items

Enter choice:
```

## 📸 Screenshots

Add screenshots of the application running successfully here.

<!-- Replace these paths with your actual screenshots -->

![Library Menu](screenshots/menu.png)

![Library Catalog](screenshots/catalog.png)

![Library Report](screenshots/report.png)

## 🔒 Validation and Business Rules

The application enforces several rules:

- Item titles cannot be null or empty.
- DVD runtime must be greater than zero.
- Member names cannot be null or empty.
- Member borrowing limits must be positive.
- An already borrowed item cannot be borrowed again.
- Members cannot exceed their borrowing limits.
- Members cannot return items they did not borrow.

A custom `LibraryException` handles library-specific business rule violations.

## 👨‍💻 Author

**Algo**

Developed as part of a Java Object-Oriented Programming assignment.

---

⭐ If you find this project useful, feel free to explore the source code and its implementation of OOP concepts.
