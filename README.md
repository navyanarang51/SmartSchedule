# SmartSchedule
### Automated Timetable Management & Conflict Detection System

**A Java-based timetable management application with MySQL database integration, automated scheduling validation, and persistent data storage.**

---

## 📌 Project Overview

SmartSchedule is an automated timetable management system developed using Java and MySQL. It is designed to simplify academic timetable management by providing functionality to create, view, update, search, and delete timetable entries.

Traditional timetable management can involve overlapping classes, classroom allocation issues, teacher scheduling conflicts, and inefficient record management.

SmartSchedule addresses these challenges through automated conflict detection and centralized database management.

The application uses Object-Oriented Programming principles, JDBC connectivity, and a structured Data Access Object (DAO) architecture to provide a reliable and maintainable solution.

## 🎯 Objectives

- Simplify academic timetable management.
- Detect scheduling conflicts before saving timetable entries.
- Maintain organized records of teachers, subjects, classrooms, and student groups.
- Provide efficient timetable searching and sorting.
- Store timetable records permanently using MySQL.
- Identify available time slots.
- Support timetable data export.
- Demonstrate practical implementation of Java OOP and database concepts.

## ✨ Features

### 1. Timetable Management
- Add new timetable entries.
- View all stored timetable records.
- Update existing timetable entries.
- Delete timetable records.
- Automatically generate unique record IDs.

### 2. Automated Conflict Detection

The system validates timetable entries before saving them.

It identifies three major types of scheduling conflicts:

| Conflict Type | Description |
|---|---|
| Teacher Conflict | Detects overlapping schedules assigned to the same teacher. |
| Classroom Conflict | Prevents multiple classes from using the same classroom simultaneously. |
| Student Group Conflict | Detects overlapping classes assigned to the same student group. |

Conflicting entries are rejected to maintain timetable consistency.

### 3. Database Integration
- MySQL database connectivity using JDBC.
- Dedicated DAO layer for database operations.
- SQL-based CRUD functionality.
- Prepared statements for database queries.
- Automatic loading of saved timetable records at application startup.
- Persistent storage across application restarts.

### 4. Search and Sorting
- Search timetable entries using relevant information.
- Sort entries by day and starting time.
- Display schedules for individual days.
- Group timetable records by teacher.
- Retrieve unique subjects.

### 5. Free Slot Detection
- Analyze existing timetable schedules.
- Identify available time slots.
- Help organize academic schedules more efficiently.

### 6. CSV Export
- Export timetable records into CSV format.
- Generate structured and portable timetable data.
- Allow exported records to be accessed through spreadsheet applications.

---

## 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java | Core application development |
| Object-Oriented Programming | Application design and structure |
| JDBC | Database connectivity |
| MySQL | Relational database management |
| MySQL Workbench | Database administration |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |
| CSV | Data export |

### External Dependency

The project uses MySQL Connector/J:

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.5.0</version>
</dependency>
```

---

## 🏗️ System Architecture

SmartSchedule follows a layered architecture that separates user interaction, business logic, and database operations.

### Architecture Diagram

```text
                 USER
                   |
                   v
             Main.java
          (Terminal Interface)
                   |
                   v
          TimetableService
           (Business Logic)
                   |
          +--------+--------+
          |                 |
          v                 v
   Conflict Detection   TimetableDAO
                        (Data Access)
                             |
                             v
                        DBConnection
                             |
                             v
                         MySQL DB
```

### Project Components

| Component | Description |
|---|---|
| `Main.java` | Handles the terminal interface, menu options, and user interaction. |
| `TimetableService.java` | Contains timetable business logic, validation, and scheduling operations. |
| `TimetableDAO.java` | Performs database operations such as INSERT, SELECT, UPDATE, and DELETE. |
| `DBConnection.java` | Manages JDBC connectivity with MySQL. |
| `TimetableEntry.java` | Represents an individual timetable record. |
| `Person.java` | Abstract parent class representing a person. |
| `Teacher.java` | Extends Person and stores teacher-specific information. |
| `Subject.java` | Represents subject details and subject codes. |
| `TimetableConflictException.java` | Handles timetable scheduling conflicts through a custom exception. |

---

## 🧠 Object-Oriented Programming Concepts

SmartSchedule demonstrates the practical application of core Java OOP concepts.

### 1. Encapsulation
Model classes encapsulate their data using access modifiers and provide controlled access through constructors and getter methods.

### 2. Inheritance
The `Teacher` class inherits common attributes and behavior from the abstract `Person` class.

### 3. Abstraction
The abstract `Person` class defines a common structure and requires subclasses to implement specific behavior.

### 4. Polymorphism
Method overriding is demonstrated through methods such as `getDetails()` in subclasses.

### 5. Comparable Interface
`TimetableEntry` implements `Comparable<TimetableEntry>` to define natural ordering based on the day and starting time.

### 6. Exception Handling
Custom exception handling is used to detect and communicate scheduling conflicts and invalid operations.

### 7. DAO Design Pattern
The Data Access Object pattern separates database operations from business logic, improving maintainability and code organization.

---

## 🗄️ Database Design

**Database:** `timetable_db`

**Main Table:** `timetable_entries`

The database stores timetable information using the following attributes:

| Column | Description |
|---|---|
| `id` | Unique timetable entry ID (Primary Key) |
| `student_group` | Assigned student group |
| `teacher` | Teacher name |
| `subject` | Subject name |
| `classroom` | Assigned classroom |
| `class_day` | Scheduled day |
| `start_time` | Class starting time |
| `end_time` | Class ending time |
| `teacher_id` | Teacher identifier |
| `department` | Teacher's department |
| `subject_code` | Subject identification code |

The `id` column uses `AUTO_INCREMENT` to generate unique identifiers for new timetable entries.

### Database Operations

The application supports the following database operations:

- `INSERT` – Add timetable entries.
- `SELECT` – Retrieve timetable records.
- `UPDATE` – Modify existing entries.
- `DELETE` – Remove timetable entries.

---

## ⚙️ Installation & Setup

### Prerequisites

Ensure the following tools are available:

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE
- MySQL Server
- MySQL Workbench
- Maven support

### 1. Clone the Repository

```bash
git clone <repository-url>
```

Navigate into the project directory:

```bash
cd SmartSchedule
```

### 2. Configure the Database

Create the database in MySQL Workbench:

```sql
CREATE DATABASE timetable_db;
```

Select the database:

```sql
USE timetable_db;
```

Create the timetable table:

```sql
CREATE TABLE timetable_entries (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    student_group VARCHAR(100),
    teacher VARCHAR(100),
    subject VARCHAR(100),
    classroom VARCHAR(100),
    class_day VARCHAR(20),
    start_time TIME,
    end_time TIME,
    teacher_id VARCHAR(50),
    department VARCHAR(100),
    subject_code VARCHAR(50)
);
```

**Note:** If the database and table already exist, use the existing schema instead of recreating or overwriting them. Ensure that the column names and data types are compatible with the application.

### 3. Configure Database Connectivity

Update the local database connection settings in `DBConnection.java` to match the MySQL installation.

The application expects a MySQL database named `timetable_db` running locally on the configured connection endpoint.

### 4. Resolve Dependencies

Open the project in IntelliJ IDEA and allow Maven to download the required dependencies.

Alternatively, use:

```bash
mvn clean install
```

### 5. Run the Application

Navigate to:

```text
src/main/java/com/smartschedule/Main.java
```

Run `Main.java` to launch the application.

On successful database connectivity, the application loads the existing timetable records and displays the main menu.

---

## 🖥️ Application Workflow

The application provides a menu-driven terminal interface.

| Operation | Functionality |
|---|---|
| Add Entry | Create a timetable record |
| View Timetable | Display stored records |
| Update Entry | Modify an existing record |
| Delete Entry | Remove a record |
| Search | Find matching timetable entries |
| Free Slots | Identify available time slots |
| CSV Export | Export timetable information |
| Exit | Close the application |

### General Workflow

1. Launch the application.
2. Establish a connection with the MySQL database.
3. Load existing timetable records.
4. Select an operation from the terminal menu.
5. Enter the required timetable information.
6. Validate the entry for scheduling conflicts.
7. Save valid changes to the database.
8. Display the updated timetable information.

---

## 🔍 Testing & Validation

The following test scenarios can be used to validate the application's functionality.

| Test Case | Expected Result |
|---|---|
| Add a valid timetable entry | Entry is saved successfully. |
| Add an overlapping classroom entry | Classroom conflict is detected. |
| Add an overlapping student group entry | Student-group conflict is detected. |
| Add an overlapping teacher entry | Teacher conflict is detected when matching teacher identifiers are available. |
| Update an existing entry | Database record is updated. |
| Delete an existing entry | Database record is deleted. |
| Restart the application | Previously stored records are loaded. |
| Search for an existing record | Matching records are displayed. |
| Export timetable data | CSV file is generated. |

---

## 🔐 Reliability & Data Management

SmartSchedule incorporates several practices to improve application reliability:

- Prepared statements for database operations.
- Separation of business logic and data access.
- Input validation before processing timetable records.
- Custom exception handling for scheduling conflicts.
- Database-generated unique identifiers.
- Persistent storage through MySQL.
- Structured model classes for timetable data.

---

## 🚀 Future Enhancements

The project can be extended with additional capabilities:

- Graphical User Interface using Java Swing or JavaFX.
- Automated timetable generation.
- Advanced scheduling algorithms.
- Role-based access for administrators, teachers, and students.
- Classroom availability optimization.
- PDF timetable generation.
- Weekly timetable visualization.
- Notification and reminder functionality.
- Reporting and scheduling analytics.
- Cloud-based database integration.

---

## 📚 Learning Outcomes

This project provides practical exposure to:

- Java programming and application development.
- Object-Oriented Programming principles.
- Inheritance, abstraction, and polymorphism.
- Comparable interface and collection handling.
- JDBC database connectivity.
- MySQL and SQL CRUD operations.
- DAO design pattern.
- Exception handling and input validation.
- Database-integrated application architecture.
- Software testing and debugging.

---

## 📄 License

This project is developed for educational and learning purposes.

---

<p align="center">

### SmartSchedule

**Organize Smarter. Schedule Better. Detect Conflicts Automatically.**

</p>
