# 🍴 Recipe Box — Java + MySQL Project

A beginner Java + SQL project to store, search, and scale recipes.

---

## 📁 Project Structure

```
RecipeBox/
├── src/
│   ├── Main.java          ← Start here (runs the app)
│   ├── DBConnection.java  ← MySQL connection settings
│   ├── Recipe.java        ← Recipe data model
│   └── RecipeDAO.java     ← All database operations (SQL)
├── setup_database.sql     ← Run this in MySQL first
└── README.md
```

---

## 🖥️ STEP-BY-STEP SETUP GUIDE

### STEP 1 — Install Requirements

| Tool | Download Link |
|------|--------------|
| Java JDK 17+ | https://www.oracle.com/java/technologies/downloads/ |
| MySQL 8.0 | https://dev.mysql.com/downloads/installer/ |
| IntelliJ IDEA (free) | https://www.jetbrains.com/idea/download/ |
| MySQL Connector/J JAR | https://dev.mysql.com/downloads/connector/j/ |

> When downloading MySQL Connector, choose "Platform Independent" → download the ZIP → extract it → you'll find `mysql-connector-j-x.x.x.jar` inside.

---

### STEP 2 — Setup the Database

1. Open **MySQL Workbench** (installed with MySQL)
2. Connect to your local MySQL server
3. Click **File → Open SQL Script** and open `setup_database.sql`
4. Click the ⚡ lightning bolt button to run it
5. You should see the `recipe_box` database appear on the left panel

> Alternatively, open MySQL terminal and type:
> `source C:/path/to/RecipeBox/setup_database.sql;`

---

### STEP 3 — Open Project in IntelliJ

1. Open IntelliJ IDEA
2. Click **"Open"** and select the `RecipeBox` folder
3. Right-click `src` folder → **"Mark Directory as" → "Sources Root"**

---

### STEP 4 — Add MySQL Connector JAR

This JAR lets Java talk to MySQL.

1. In IntelliJ, go to **File → Project Structure** (Ctrl+Alt+Shift+S)
2. Click **"Libraries"** on the left
3. Click the **"+"** button → **"Java"**
4. Browse to your downloaded `mysql-connector-j-x.x.x.jar` file and select it
5. Click **OK** and **Apply**

---

### STEP 5 — Update Your Password

Open `src/DBConnection.java` and change this line:

```java
private static final String PASSWORD = "yourpassword"; // ← put your MySQL password here
```

If you never set a MySQL password during install, try leaving it as empty string `""`.

---

### STEP 6 — Run the App

1. Open `src/Main.java`
2. Click the green ▶ **Run** button next to `public static void main`
3. The app starts in the IntelliJ terminal at the bottom

---

## 🎮 How to Use the App

```
╔══════════════════════════════╗
║      🍴  RECIPE  BOX  🍴      ║
╚══════════════════════════════╝

┌─────────────────────────────┐
│  1. Add New Recipe           │
│  2. Add Ingredient to Recipe │
│  3. View All Recipes         │
│  4. View Recipe (+ Scaling)  │
│  5. Search by Ingredient     │
│  6. Delete a Recipe          │
│  7. Exit                     │
└─────────────────────────────┘
```

**Recommended first steps:**
1. Choose option **3** to see the 2 sample recipes already loaded
2. Choose option **4**, enter ID `1`, and servings `4` to see scaling in action
3. Choose option **5** and type `garlic` to search by ingredient
4. Choose option **1** to add your own recipe

---

## ❌ Common Errors & Fixes

| Error | Fix |
|-------|-----|
| `Unknown database 'recipe_box'` | You haven't run `setup_database.sql` yet |
| `Access denied for user 'root'` | Wrong password in `DBConnection.java` |
| `ClassNotFoundException: com.mysql.cj.jdbc.Driver` | MySQL Connector JAR not added (Step 4) |
| `Communications link failure` | MySQL server is not running — start it from MySQL Workbench or Services |

---

## 💡 What Java + SQL Concepts This Project Teaches

- **JDBC** — connecting Java to a database
- **PreparedStatement** — safe SQL queries (prevents SQL injection)
- **ResultSet** — reading data returned from SQL
- **Many-to-Many relationships** — recipes ↔ ingredients via a linking table
- **JOIN queries** — combining data from multiple tables
- **CRUD operations** — Create, Read, Update, Delete
