# 🧑‍🎓 Hibernate Student CRUD Application

## 🎯 Objective
Build a simple Hibernate ORM application that performs **Create, Read, Update, and Delete (CRUD)** operations on a `Student` entity using MySQL.

## 🧠 Concepts Demonstrated
- Hibernate ORM with Annotation Mapping (`@Entity`, `@Id`, `@Column`)
- SessionFactory and Session for persistence management
- Full CRUD implementation with DAO pattern

## ⚙️ Setup Instructions

### 1️⃣ Database Setup (MySQL)
```sql
CREATE DATABASE school;
USE school;
```

### 2️⃣ Maven Build & Run
1. Import project into **ByteXL**, **Eclipse**, or **IntelliJ**.
2. Run:
   ```bash
   mvn clean install
   mvn exec:java -Dexec.mainClass="com.example.hibernatecrud.MainApp"
   ```

### 3️⃣ Update Database Credentials
Edit `hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">yourpassword</property>
```

## 🧩 Example Output
```
Hibernate: insert into Student (email, name) values (?, ?)
Hibernate: select student0_.id as id1_0_, student0_.email as email2_0_, student0_.name as name3_0_ from Student student0_
All Students: [Student [id=1, name=Aayush, email=aayush@example.com]]
Hibernate: update Student set email=? where id=?
Student updated successfully!
Hibernate: delete from Student where id=?
Student deleted successfully!
```

---
This demonstrates **full Hibernate CRUD operations** with Java annotations and MySQL integration 🚀
