# 📚 Book Details Management Using Hibernate ORM

## 📝 Project Description

This is a Java-based Book Details Management application developed using Hibernate ORM. The project demonstrates CRUD operations, HQL queries, Hibernate Criteria API, sorting, projections, aggregate functions, and GROUP BY operations to manage and retrieve book information from a MySQL database.

## 🛠️ Technologies Used

- Java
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
- Retrieve Book Details by ID
- Display All Book Records
- Delete Book Details by ID

### 2. HQL (Hibernate Query Language)

Implemented HQL queries for:

- Retrieve distinct author names using GROUP BY
- Sort book prices in descending order using ORDER BY
- Retrieve books within a specific price range using BETWEEN
- Fetch book details using WHERE conditions and named parameters
- Search book records using the LIKE operator

### 3. Hibernate Criteria API

Implemented different database operations using Hibernate Criteria API and the `Restrictions` class.

**Restrictions Methods:**

- `Restrictions.eq()` – Equal condition
- `Restrictions.gt()` – Greater than condition
- `Restrictions.ge()` – Greater than or equal condition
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
- `Restrictions.and()` – Combine conditions using AND
- `Restrictions.or()` – Combine conditions using OR
- `Restrictions.conjunction()` – Combine multiple conditions using AND
- `Restrictions.disjunction()` – Combine multiple conditions using OR
- `Restrictions.allEq()` – Match multiple properties using equality conditions

### 4. Sorting and Pagination

Implemented sorting and result limitation using Hibernate Criteria API.

- Sort book prices in ascending order using `Order.asc()`
- Sort book names in ascending order using `Order.asc()`
- Limit the number of retrieved records using `setMaxResults()`

### 5. Projection

Implemented projections to retrieve specific columns instead of complete entity objects.

- Single-column projection – Retrieve only book names.
- Multiple-column projection – Retrieve book names and author names.
- Conditional projection – Retrieve book names and author names based on a specific author.
- Sort projected results and limit the number of records.

### 6. Aggregate Functions Using Projection

Implemented aggregate functions using Hibernate Projections.

- `Projections.max()` – Retrieve maximum book price
- `Projections.min()` – Retrieve minimum book price
- `Projections.count()` – Count total books
- `Projections.avg()` – Calculate average book price
- `Projections.sum()` – Calculate total book price

### 7. GROUP BY Using HQL and Criteria API

Implemented GROUP BY operations using both HQL and Hibernate Criteria API.

- HQL GROUP BY – Retrieve author names without duplicate values.
- Criteria GROUP BY – Group books by author and count the number of books for each author using `Projections.groupProperty()` and `Projections.count()`.

## 📖 Entity Details

The project contains a `Book` entity mapped to the `book_details` database table.

| Field | Description |
|---|---|
| bookId | Unique Book ID |
| bookName | Name of the Book |
| bookAuthor | Author of the Book |
| bookPrice | Price of the Book |

## 🔄 Session Management

- Created a single `SessionFactory` instance and reused it across DAO methods.
- Used a separate Session for database operations.
- Used Hibernate `Transaction` for insert, update, and delete operations.
- Closed Sessions after database operations.

## 🗄️ Database Setup

### Step 1: Create Database

```sql
CREATE DATABASE hibernate_db;
```

### Step 2: Select Database

```sql
USE hibernate_db;
```

### Step 3: Configure Hibernate

Configure your MySQL database credentials and connection details in `hibernate.cfg.xml`.

Update the following properties according to your local database configuration:

1. JDBC Driver
2. Database URL
3. Username
4. Password
5. Hibernate Dialect

## 👩‍💻 Author

**Diksha Ghogare**

## 📌 Project Type

Hibernate ORM-Based Database Management Project
