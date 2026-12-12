# SmartSchedule
### Automated Timetable Management & Conflict Detection System

SmartSchedule is a Java-based timetable management application designed to simplify academic scheduling through automated conflict detection, database integration, and efficient timetable organization.

The application allows users to create, view, update, delete, and search timetable entries while identifying scheduling conflicts involving teachers, classrooms, and student groups.

Built using **Core Java, Object-Oriented Programming, Java Collections, JDBC, and MySQL**, SmartSchedule demonstrates the practical implementation of software engineering concepts in a real-world academic scheduling system.

---

## Key Features

### 1. Timetable Management
- Add new timetable entries.
- View all scheduled classes.
- Update existing timetable records.
- Delete timetable entries.
- Search entries using teacher names, teacher IDs, subjects, rooms, and student groups.

### 2. Automated Conflict Detection

SmartSchedule automatically checks for scheduling conflicts before adding or updating timetable entries.

It identifies:

- **Teacher Conflicts:** Prevents the same teacher from being assigned to overlapping classes.
- **Classroom Conflicts:** Detects multiple classes scheduled in the same room at overlapping times.
- **Student Group Conflicts:** Identifies overlapping classes assigned to the same student group.

The system uses time-interval overlap checking to validate timetable entries.

### 3. Free Slot Detection

- Identifies available time slots for a particular student group.
- Supports day-wise timetable analysis.
- Displays available slots within the configured 09:00–17:00 scheduling window.

### 4. Database Integration

SmartSchedule uses MySQL for persistent data storage.

- JDBC-based database connectivity.
- PreparedStatement-based SQL operations.
- Automatic loading of existing timetable records.
- Database-backed Create, Read, Update, and Delete operations.
- Automatic generation of timetable entry IDs.

### 5. CSV Export

- Export timetable records into CSV format.
- Includes teacher, subject, classroom, timing, and student group information.
- Handles commas, quotation marks, and null values.
- Supports opening exported data in spreadsheet applications.

### 6. Timetable Organization

- Sort timetable entries by day and starting time.
- Retrieve entries for a particular day.
- Identify unique subjects.
- Group timetable entries by teacher.

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| MySQL | Relational database management |
| JDBC | Java-MySQL connectivity |
| Maven | Dependency management and project build |
| Java Collections Framework | Managing timetable records |
| Java Streams API | Searching, sorting, filtering, and grouping |
| CSV | Timetable data export |
| IntelliJ IDEA | Development environment |

---

## Project Architecture

The application follows a modular, layered structure to separate data models, database operations, business logic, and user interaction.

```text
SmartSchedule/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── smartschedule/
│                   │
│                   ├── Main.java
│                   │
│                   ├── model/
│                   │   ├── Person.java
│                   │   ├── Student.java
│                   │   ├── Teacher.java
│                   │   ├── Subject.java
│                   │   └── TimetableEntry.java
│                   │
│                   ├── DAO/
│                   │   └── TimetableDAO.java
│                   │
│                   ├── service/
│                   │   └── TimetableService.java
│                   │
│                   ├── exception/
│                   │   └── TimetableConflictException.java
│                   │
│                   ├── file/
│                   │   └── CSVHandler.java
│                   │
│                   └── util/
│                       └── DBConnection.java
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## Application Workflow

1. The application establishes a connection with the MySQL database.
2. Existing timetable records are retrieved through the DAO layer.
3. Users interact with the application through a menu-driven console interface.
4. Timetable operations are processed by the service layer.
5. Conflict detection validates scheduling constraints.
6. Valid changes are persisted in the MySQL database.
7. Users can search, organize, and export timetable records.

---

## Database Structure

The application uses a MySQL database named:

` timetable_db `

### Table: timetable_entries

| Column | Description |
|---|---|
| id | Unique timetable entry identifier |
| student_group | Assigned student group |
| teacher | Teacher name |
| subject | Subject name |
| classroom | Assigned classroom |
| class_day | Day of the scheduled class |
| start_time | Class starting time |
| end_time | Class ending time |
| teacher_id | Teacher identifier |
| department | Teacher department |
| subject_code | Subject identifier |

The `id` column is configured as an auto-incrementing primary key.

---

## Java Concepts Implemented

SmartSchedule incorporates several important Java programming concepts:

- **Object-Oriented Programming:** Encapsulation, inheritance, abstraction, and polymorphism.
- **Collections Framework:** ArrayList, List, Set, and Map.
- **Java Streams API:** Filtering, sorting, mapping, and grouping operations.
- **Comparable Interface:** Custom timetable sorting.
- **Exception Handling:** Custom checked exceptions and runtime error handling.
- **JDBC:** Database connectivity and SQL execution.
- **File Handling:** BufferedReader, BufferedWriter, and CSV generation.
- **Java Date and Time API:** DayOfWeek and LocalTime for scheduling operations.
- **Generic Programming:** Reusable lookup functionality.

---

## Setup and Installation

### Prerequisites

Make sure the following are installed:

- Java Development Kit (JDK 17 or later)
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Apache Maven

### 1. Clone the Repository

```bash
git clone <YOUR_REPOSITORY_URL>
```

### 2. Navigate to the Project

```bash
cd SmartSchedule
```

### 3. Configure the Database

Create the database in MySQL:

```sql
CREATE DATABASE timetable_db;
```

Create the required table:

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

### 4. Configure Database Connectivity

Configure the MySQL connection in `DBConnection.java` using environment variables or your local configuration.

Required configuration:

- Database URL
- Database username
- Database password

Do not commit credentials or private configuration files to the repository.

### 5. Build the Project

```bash
mvn clean install
```

### 6. Run the Application

Run `Main.java` from your IDE.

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

## Error Handling and Validation

SmartSchedule includes validation mechanisms to improve data consistency and application reliability.

- Prevents empty required fields.
- Validates timetable start and end times.
- Rejects invalid day values.
- Prevents overlapping scheduling assignments.
- Handles database operation failures.
- Handles file-related exceptions during CSV export.
- Uses prepared statements for database operations.

---

## Future Enhancements

Potential improvements include:

- Graphical user interface using Java Swing or JavaFX.
- Role-based access for administrators, teachers, and students.
- Advanced timetable generation algorithms.
- Automated timetable optimization.
- Weekly and monthly timetable reports.
- Advanced filtering and reporting.
- Enhanced scheduling constraints and validation.

---

## Project Highlights

SmartSchedule brings together Java programming, relational database management, and practical scheduling logic in one integrated application.

Its modular architecture separates responsibilities across different layers, while database persistence ensures that timetable records remain available between application sessions.

The project demonstrates how fundamental Java concepts and database technologies can be combined to develop a practical academic management solution.

---

**SmartSchedule | Automated Timetable Management & Conflict Detection System**
