# Student Management System

A beginner-friendly Java application that manages student records using JDBC and MySQL.

## Features

- Add new student records
- View all students
- Search students by ID
- Update student details
- Delete student records
- Input validation for student details
- Duplicate email handling
- Menu-driven console interface

## Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- IntelliJ IDEA

## Database Setup

1. Create a database named `StudentManagementDB`.
2. Create a table named `Students` with the following columns:

```sql
CREATE TABLE Students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT,
    email VARCHAR(100) UNIQUE,
    course VARCHAR(50)
);
```

3. Update your MySQL connection URL, username and password in the Java code.
4. Add MySQL Connector/J to the project.

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Configure your MySQL database.
4. Run `StudentManagement.java`.
5. Use the console menu to manage student records.

## Learning Outcomes

This project helped me understand:
- Connecting Java applications with MySQL using JDBC.
- Performing CRUD operations.
- Using PreparedStatement and ResultSet.
- Handling SQL exceptions.
- Implementing input validation in Java.


## Screenshots

### 1. Main Menu
![Main Menu](screenshots/main-menu.png)

### 2. Add Student
![Add Student](screenshots/add-student.png)

### 3. View All Students
![View Students](screenshots/view-students.png)

### 4. Search Student
![Search Student](screenshots/search-student.png)

### 5. Update Student
![Update Student](screenshots/update-student.png)

### 6. Delete Student
![Delete Student](screenshots/delete-student.png)


## Author

B.Tech Computer Science Student