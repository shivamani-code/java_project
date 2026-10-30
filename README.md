# 🎓 Student Record System (Java)

A menu-driven console app in Java to manage student records – add, view, search, update and delete students.

## ✨ Features

- **Add Student** – ID, name, age and course (duplicate IDs are rejected)
- **View Students** – all records in a simple table
- **Search Student** – by ID
- **Update Student** – change name, age and course by ID
- **Delete Student** – remove a record by ID
- **Exit**

Records are held in memory (parallel `ArrayList`s) while the program runs.

## 🛠️ Tech Stack

- Java (JDK 8+)
- `java.util.ArrayList`, `java.util.Scanner`

## 📁 Project Structure

```
java_project/
└── StudentRecords.java   # Complete application
```

## 🚀 Run Locally

```bash
git clone https://github.com/shivamani-code/java_project.git
cd java_project
javac StudentRecords.java
java StudentRecords
```

## 🖥️ Sample Menu

```
===== STUDENT RECORD SYSTEM =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Choose option:
```
