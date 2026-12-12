# SmartSchedule
### Automated Timetable Management & Conflict Detection System

SmartSchedule is a Java-based academic timetable management application designed to simplify scheduling operations through automated conflict detection, database integration, and efficient timetable organization.

The application enables users to add, view, update, delete, and search timetable entries while automatically identifying scheduling conflicts involving teachers, classrooms, and student groups.

Developed using **Core Java, Object-Oriented Programming, JDBC, MySQL, and Maven**, SmartSchedule demonstrates the practical application of software engineering principles in an academic scheduling environment.

---

## Features

### 1. Timetable Management
- Add new timetable entries.
- View all existing timetable records.
- Update timetable information.
- Delete scheduled entries.
- Search records using teacher names, teacher IDs, subjects, classrooms, and student groups.

### 2. Automated Conflict Detection

The application validates timetable entries before saving or updating records.

It detects three major types of conflicts:

- **Teacher Conflict:** Identifies overlapping classes assigned to the same teacher.
- **Classroom Conflict:** Prevents multiple classes from occupying the same classroom simultaneously.
- **Student Group Conflict:** Detects overlapping classes assigned to the same student group.

Time-interval overlap checking is used to validate scheduling constraints.

### 3. Free Slot Detection
- Identifies available time slots for a selected day.
- Analyzes existing timetable entries.
- Displays available slots within the configured 09:00–17:00 scheduling window.

### 4. MySQL Database Integration
- JDBC-based database connectivity.
- Persistent storage of timetable records.
- Automatic retrieval of existing records.
- Database-backed CRUD operations.
- PreparedStatement-based SQL execution.
- Automatic generation of timetable entry IDs.

### 5. CSV Export
- Export timetable records into CSV format.
- Includes scheduling, teacher, subject, and classroom information.
- Handles special characters and null values.
- Supports spreadsheet-compatible data storage.

### 6. Data Organization
- Sort timetable entries by day and starting time.
- Retrieve schedules for a specific day.
- Identify unique subjects.
- Group timetable entries by teacher.

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Relational database |
| JDBC | Database connectivity |
| Maven | Dependency management |
| Java Collections Framework | Data management |
| Java Streams API | Filtering, sorting, and grouping |
| CSV | Data export |
| IntelliJ IDEA | Development environment |

---

## Project Architecture

The project follows a modular architecture that separates data models, database operations, business logic, exception handling, and file management.

```text
SmartSchedule/
│
├── src/
│   └── main/
│       └── java/
│           ├── TestConnection.java
│           │
│           └── com/
│               └── smartschedule/
│                   │
│                   ├── Main.java
│                   │
│                   ├── DAO/
│                   │   └── TimetableDAO.java
│                   │
│                   ├── exception/
│                   │   └── TimetableConflictException.java
│                   │
│                   ├── file/
│                   │   └── CSVHandler.java
│                   │
│                   ├── model/
│                   │   ├── Person.java
│                   │   ├── Subject.java
│                   │   ├── Teacher.java
│                   │   └── TimetableEntry.java
│                   │
│                   ├── service/
│                   │   └── TimetableService.java
│                   │
│                   └── DBConnection.java
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## Application Architecture Layers

| Layer | Responsibility |
|---|---|
| Model | Represents timetable entities and their attributes |
| DAO | Handles database operations |
| Service | Implements business logic and conflict detection |
| Exception | Handles custom timetable-related exceptions |
| File | Manages CSV export and file operations |
| Main | Provides the menu-driven user interface |
| Database Connection | Establishes connectivity with MySQL |

---

## Database Design

**Database Name:** `timetable_db`

**Table Name:** `timetable_entries`

| Column | Description |
|---|---|
| id | Unique timetable entry ID |
| student_group | Assigned student group |
| teacher | Teacher name |
| subject | Subject name |
| classroom | Assigned classroom |
| class_day | Scheduled day |
| start_time | Class starting time |
| end_time | Class ending time |
| teacher_id | Teacher identifier |
| department | Teacher department |
| subject_code | Subject identifier |

The `id` column serves as the auto-incrementing primary key.

---

## Java Concepts Implemented

SmartSchedule incorporates the following Java programming concepts:

- **Object-Oriented Programming:** Encapsulation, inheritance, abstraction, and polymorphism.
- **Collections Framework:** ArrayList, List, Set, and Map.
- **Java Streams API:** Filtering, mapping, sorting, and grouping.
- **Comparable Interface:** Custom sorting of timetable entries.
- **Exception Handling:** Custom checked exceptions and runtime exception handling.
- **JDBC:** Database connectivity and SQL operations.
- **File Handling:** BufferedReader, BufferedWriter, and CSV generation.
- **Java Date and Time API:** DayOfWeek and LocalTime.
- **Generic Programming:** Reusable lookup functionality.

---

## Application Workflow

1. Establishes a connection with the MySQL database.
2. Retrieves existing timetable records.
3. Displays a menu-driven console interface.
4. Accepts user input for timetable operations.
5. Validates entries using scheduling rules.
6. Detects teacher, classroom, and student group conflicts.
7. Saves valid changes to the database.
8. Allows users to search, organize, and export timetable records.

---

## Application Menu

```text
========== SMARTSCHEDULE ==========

1. Add timetable entry
2. View timetable
3. Update timetable entry
4. Delete timetable entry
5. Search timetable
6. Find free slots
7. Export timetable to CSV
0. Exit

Enter choice:
```

---

## Installation and Setup

### Prerequisites

- Java Development Kit (JDK 17 or later)
- MySQL Server
- Apache Maven
- IntelliJ IDEA or another Java IDE

### 1. Clone the Repository

```bash
git clone https://github.com/navyanarang51/SmartSchedule.git
```

### 2. Navigate to the Project Directory

```bash
cd SmartSchedule
```

### 3. Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE timetable_db;
```

### 4. Create the Required Table

```sql
USE timetable_db;

CREATE TABLE timetable_entries (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_group VARCHAR(100) NOT NULL,
    teacher VARCHAR(100) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    classroom VARCHAR(100) NOT NULL,
    class_day VARCHAR(20) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    teacher_id VARCHAR(50),
    department VARCHAR(100),
    subject_code VARCHAR(50)
);
```

### 5. Configure Database Connectivity

Configure the database connection in `DBConnection.java`.

Provide the following configuration through environment variables or local configuration:

- Database URL
- Database username
- Database password

**Important:** Never commit database credentials or private configuration files to the repository.

### 6. Build the Project

```bash
mvn clean install
```

### 7. Run the Application

Open the project in IntelliJ IDEA and run:

`Main.java`

---

## Validation and Error Handling

The application incorporates validation mechanisms to maintain data consistency and reliability.

- Validates required timetable fields.
- Ensures class end time is later than start time.
- Checks scheduling conflicts before database operations.
- Handles invalid input and database exceptions.
- Uses prepared statements for SQL execution.
- Handles file-related exceptions during CSV export.

---

## Future Enhancements

Potential improvements include:

- Graphical user interface using Java Swing or JavaFX.
- Role-based access for administrators, teachers, and students.
- Automated timetable generation.
- Advanced timetable optimization algorithms.
- Weekly and monthly timetable reports.
- Advanced scheduling constraints.
- Enhanced analytics and reporting.

---

## Project Highlights

SmartSchedule demonstrates the integration of Java programming, object-oriented design, relational database management, and practical scheduling algorithms.

Its modular architecture promotes separation of concerns, while JDBC and MySQL provide persistent data storage. Automated conflict detection helps maintain scheduling consistency and reduces manual timetable management effort.

The project serves as an implementation of core Java and database concepts through a practical academic management application.

---

**SmartSchedule | Automated Timetable Management & Conflict Detection System**
