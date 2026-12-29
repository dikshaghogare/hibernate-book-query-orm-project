# 📚 Book Details Management Using Hibernate ORM

## 📝 Project Description

This project is a Java-based Book Details Management application developed using Hibernate ORM. It demonstrates CRUD operations, HQL queries, and Hibernate Criteria API to manage and retrieve book information from a MySQL database.

## 🛠️ Technologies Used

- Java
- Hibernate ORM 5.6
- MySQL
- HQL (Hibernate Query Language)
- Hibernate Criteria API
- JPA Annotations
- Lombok
- Maven

## 📂 Project Structure

```text
com.hibernate
│
├── BookMain.java
│
├── dao
│   └── BookDao.java
│
├── entity
│   └── Book.java
│
└── imple
    └── BookDaoImple.java
```

## ✨ Features Implemented

### 1. CRUD Operations

- Insert Book Details
- Update Book Details
- Retrieve Book Details By ID
- Display All Book Records
- Delete Book Details By ID

### 2. HQL (Hibernate Query Language)

- Retrieve author names using GROUP BY
- Sort book prices in descending order
- Retrieve books within a specific price range
- Fetch book details using WHERE conditions
- Search book details using LIKE operator

### 3. Hibernate Criteria API

Implemented different methods using the Hibernate `Restrictions` class.

**Restrictions Methods:**

- `Restrictions.eq()` – Equal condition
- `Restrictions.gt()` – Greater than condition
- `Restrictions.lt()` – Less than condition
- `Restrictions.le()` – Less than or equal condition
- `Restrictions.between()` – Between two values
- `Restrictions.like()` – Pattern matching
- `Restrictions.ilike()` – Case-insensitive pattern matching
- `Restrictions.isNull()` – Check NULL values
- `Restrictions.isNotNull()` – Check NOT NULL values
- `Restrictions.in()` – Match multiple values
- `Restrictions.ne()` – Not equal condition
- `Restrictions.not()` – Negate a condition
- `Restrictions.or()` – Combine conditions using OR
- `Restrictions.conjunction()` – Combine conditions using AND
- `Restrictions.disjunction()` – Combine conditions using OR
- `Restrictions.allEq()` – Match multiple properties using equality conditions

## 📖 Entity Details

The project contains a `Book` entity mapped to the `book_details` database table.

| Field | Description |
|---|---|
| bookId | Unique Book ID |
| bookName | Name of the Book |
| bookAuthor | Author of the Book |
| bookPrice | Price of the Book |

## 🏷️ JPA Annotations Used

- `@Entity`
- `@Table`
- `@Id`
- `@GeneratedValue`
- `@Column`
- `@PrePersist`
- `@Check`

## 🗄️ Database Setup

**Step 1: Create Database**

```sql
CREATE DATABASE hibernate_db;
```

**Step 2: Select Database**

```sql
USE hibernate_db;
```

**Step 3: Configure Hibernate**

Configure your MySQL database credentials and connection details in hibernate.cfg.xml.

Update the following properties according to your local database configuration:

JDBC Driver

Database URL

Username

Password

Hibernate Dialect

Note: Do not upload your actual database password or other sensitive credentials to GitHub.
## 👩‍💻 Author

**Diksha Ghogare**

## 📌 Project Type

Console-Based Java Application | Database Management Project
