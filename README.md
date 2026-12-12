# SmartSchedule
### Automated Timetable Management & Conflict Detection System

**A Java-based timetable management application integrated with MySQL for efficient scheduling, automated conflict detection, and persistent timetable storage.**

---

## 📌 Overview

SmartSchedule is a Java-based timetable management system designed to simplify the process of creating, organizing, updating, and managing academic timetables.

Managing academic schedules manually can lead to scheduling conflicts, overlapping classes, inefficient classroom utilization, and difficulties in maintaining accurate records. SmartSchedule addresses these challenges through an automated scheduling system that validates timetable entries, detects conflicts, and stores timetable information in a MySQL database.

The application provides a menu-driven terminal interface through which users can manage timetable records while benefiting from object-oriented programming principles, JDBC-based database connectivity, and structured data access.

The project combines **Java, Object-Oriented Programming, JDBC, and MySQL** to demonstrate the development of a practical, database-integrated software application.

## 🎯 Project Objectives

- Automate academic timetable management.
- Prevent overlapping classes and scheduling conflicts.
- Maintain structured records of teachers, subjects, classrooms, and student groups.
- Provide efficient timetable searching, sorting, and updating.
- Enable persistent storage using a MySQL relational database.
- Demonstrate real-world implementation of Java OOP concepts and database connectivity.
- Improve timetable organization and reduce manual scheduling errors.

## ✨ Key Features

### 1. Timetable Management
- Add new timetable entries.
- View all existing timetable records.
- Update existing timetable entries.
- Delete timetable records.
- Automatically assign unique record IDs through database auto-increment.

### 2. Automated Conflict Detection

SmartSchedule validates timetable entries before saving them.

It checks for:

- **Teacher Conflicts:** Identifies overlapping schedules assigned to the same teacher.
- **Classroom Conflicts:** Detects when the same classroom is assigned to multiple classes during overlapping time slots.
- **Student Group Conflicts:** Identifies overlapping classes assigned to the same student group.

The application rejects conflicting entries instead of saving invalid schedules.

### 3. Database Integration
- Integrated with MySQL using JDBC.
- Uses a dedicated Data Access Object (DAO) layer.
- Supports database operations through SQL queries.
- Uses prepared statements for database operations.
- Loads previously saved timetable records when the application starts.
- Maintains data persistence even after the application is closed.

### 4. Search and Organization
- Search timetable records using relevant details.
- Sort timetable entries by day and starting time.
- Display schedules for individual days.
- Organize timetable records by teacher.
- Identify unique subjects.

### 5. Free Slot Identification
- Analyze existing timetable entries.
- Identify available time slots.
- Help organize schedules more efficiently.

### 6. CSV Export
- Export timetable information into CSV format.
- Generate a portable representation of timetable records.
- Make timetable data easier to access outside the application.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java OOP | Application architecture and object modeling |
| JDBC | Java-to-MySQL connectivity |
| MySQL | Relational database management |
| MySQL Workbench | Database creation and management |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |
| CSV | Timetable data export |

### Dependencies

The project uses the MySQL Connector/J dependency to establish connectivity between Java and MySQL.

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.5.0</version>
</dependency>
```

## 🏗️ Project Architecture

SmartSchedule follows a layered structure to separate application logic, database operations, and data models.

### Application Flow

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
          +-------+-------+
          |               |
          v               v
   Conflict Detection   TimetableDAO
                        (Data Access)
                             |
                             v
                        DBConnection
                             |
                             v
                         MySQL DB
```

### Main Components

| Component | Responsibility |
|---|---|
| `Main.java` | Provides the menu-driven terminal interface and handles user input. |
| `TimetableService.java` | Implements timetable management operations and business logic. |
| `TimetableDAO.java` | Handles database operations such as INSERT, SELECT, UPDATE, and DELETE. |
| `DBConnection.java` | Establishes a connection between the Java application and MySQL. |
| `TimetableEntry.java` | Represents an individual timetable record. |
| `Person.java` | Abstract parent class representing a person. |
| `Teacher.java` | Extends Person and stores teacher-specific information. |
| `Subject.java` | Represents subject information and its code. |
| `TimetableConflictException.java` | Represents timetable scheduling conflicts. |

## 🧠 Object-Oriented Programming Concepts

SmartSchedule incorporates several important OOP concepts:

### 1. Encapsulation
Data members in model classes are protected through access modifiers, with controlled access provided through constructors and getter methods.

### 2. Inheritance
The `Teacher` class extends the abstract `Person` class, allowing common person-related properties to be reused.

### 3. Abstraction
The `Person` class is abstract and defines the common structure and behavior expected from its subclasses.

### 4. Polymorphism
Method overriding is demonstrated through the implementation of methods such as `getDetails()` in subclasses.

### 5. Comparable Interface
The `TimetableEntry` class implements `Comparable<TimetableEntry>` to define a natural ordering of timetable records based on the day and starting time.

### 6. Exception Handling
Custom exception handling is used to identify and communicate timetable conflicts and invalid scheduling operations.

### 7. DAO Design Pattern
The Data Access Object pattern separates database-related code from the application's business logic, making the application easier to maintain and extend.

## 🗄️ Database Design

**Database Name:** `timetable_db`

**Table Name:** `timetable_entries`

The primary database table stores timetable information, including:

| Column | Description |
|---|---|
| `id` | Unique timetable entry identifier |
| `student_group` | Student group assigned to the class |
| `teacher` | Teacher's name |
| `subject` | Subject name |
| `classroom` | Assigned classroom |
| `class_day` | Day of the scheduled class |
| `start_time` | Class starting time |
| `end_time` | Class ending time |
| `teacher_id` | Teacher identifier |
| `department` | Teacher's department |
| `subject_code` | Unique subject code |

The `id` column uses an auto-incrementing primary key to generate unique identifiers for timetable records.

## ⚙️ Installation & Setup

Follow these steps to run SmartSchedule locally.

### Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE
- MySQL Server
- MySQL Workbench
- Maven support

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/SmartSchedule.git
```

Navigate to the project directory:

```bash
cd SmartSchedule
```

### Step 2: Configure the Database

Open MySQL Workbench and create the database:

```sql
CREATE DATABASE timetable_db;
```

Select the database:

```sql
USE timetable_db;
```

Create the `timetable_entries` table with the required columns:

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

**Note:** If you already have the project database and table configured, do not recreate or overwrite them. Ensure that the existing table has the required columns and compatible data types.

### Step 3: Configure Database Credentials

Update the database connection configuration in `DBConnection.java`.

Use environment variables to keep database credentials outside the source code.

Example:

```java
String url = "jdbc:mysql://localhost:3306/timetable_db";
String username = "root";
String password = System.getenv("DB_PASSWORD");
```

Set the environment variable before running the application.

**Windows PowerShell:**

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

Replace the placeholder with your local MySQL password.

For IntelliJ IDEA, you can also configure `DB_PASSWORD` under:

`Run → Edit Configurations → Environment Variables`

**Security Note:** Never commit database passwords, private credentials, or environment configuration files containing secrets to GitHub.

### Step 4: Load Maven Dependencies

Open the project in IntelliJ IDEA and allow Maven to resolve the dependencies.

Alternatively, if Maven is installed and configured:

```bash
mvn clean install
```

### Step 5: Run the Application

Locate:

```text
src/main/java/com/smartschedule/Main.java
```

Run `Main.java` from IntelliJ IDEA.

On successful database connectivity, the application displays a confirmation message and loads the existing timetable records.

## 🖥️ Application Operations

The application provides a terminal-based menu for interacting with timetable records.

| Operation | Description |
|---|---|
| Add Entry | Create a new timetable record |
| View Timetable | Display stored timetable records |
| Update Entry | Modify an existing timetable record |
| Delete Entry | Remove a timetable record |
| Search | Find timetable records |
| Free Slots | Identify available scheduling slots |
| CSV Export | Export timetable information |
| Exit | Close the application |

## 🔍 Testing & Validation

The application can be tested using the following scenarios:

| Test Scenario | Expected Result |
|---|---|
| Add a valid timetable entry | Entry is saved successfully |
| Add an overlapping classroom entry | Classroom conflict is detected |
| Add an overlapping student-group entry | Student-group conflict is detected |
| Add an overlapping teacher entry | Teacher conflict is detected when teacher identifiers are available |
| Update an existing record | Database record is updated |
| Delete an existing record | Database record is removed |
| Restart the application | Previously saved records are loaded |
| Search for a valid record | Matching records are displayed |
| Export timetable | CSV file is generated |

These scenarios cover the application's core scheduling, database, and validation functionality.

## 🔐 Data Handling & Security

SmartSchedule uses JDBC to communicate with the MySQL database.

The application follows these practices:

- Prepared statements for database queries.
- Separation of database operations through the DAO layer.
- Environment variables for database credentials.
- Database-generated unique record identifiers.
- Exception handling for invalid operations and database errors.

Database credentials should remain local and must not be uploaded to the public repository.

## 🚀 Future Enhancements

SmartSchedule can be extended with additional features to improve usability and functionality.

Potential enhancements include:

- Graphical User Interface using Java Swing or JavaFX.
- Role-based access for administrators, teachers, and students.
- Automated timetable generation.
- Advanced scheduling algorithms.
- Classroom availability optimization.
- PDF timetable export.
- Weekly and monthly timetable visualization.
- Integration with notifications and reminders.
- Improved reporting and analytics.
- Cloud-based database connectivity.

## 📚 Learning Outcomes

Developing SmartSchedule provides practical experience in:

- Java application development.
- Object-oriented software design.
- Relational database management.
- JDBC connectivity.
- SQL CRUD operations.
- DAO architecture.
- Exception handling.
- Data validation and conflict detection.
- Maven dependency management.
- Building and testing a database-integrated application.


## 📄 License

This project is developed for academic and learning purposes.

If you intend to distribute it publicly, consider adding an appropriate open-source license, such as the MIT License.

---

### SmartSchedule

**Organize smarter. Schedule better. Eliminate timetable conflicts.**
