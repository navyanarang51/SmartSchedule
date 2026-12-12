# SmartSchedule — Timetable Conflict Detector

SmartSchedule is a Java console application that manages a college timetable and checks for scheduling conflicts.

## Main features

1. Add a timetable entry.
2. View all entries in day/time order.
3. Update an existing entry.
4. Delete an entry.
5. Search by teacher name, teacher ID, subject, room, or student group.
6. Find free time slots for a student group on a selected day (09:00–17:00).
7. Export the timetable to a CSV file.

## Conflict detection

When an entry is added or updated, SmartSchedule checks for another entry on the same day with an overlapping time. It rejects the entry if it uses the same teacher, classroom, or student group. Back-to-back classes are allowed.

## Technologies and Java concepts used

- Java 17
- Object-oriented programming: classes, objects, constructors, encapsulation, inheritance, and abstraction
- ArrayList and Java collections
- Comparable for sorting timetable entries
- Exception handling
- Lambda expressions and Streams for searching/filtering
- File handling for CSV export

## Requirements

- JDK 17 or newer
- Maven
- IntelliJ IDEA (recommended, but any Java IDE can be used)

## Storage

This version does not connect to any database. Timetable entries are stored in an in-memory `ArrayList` while the program is running. Entries are cleared when the application is closed. Use the CSV export option if you want to save a copy of the timetable.

## Run in IntelliJ IDEA

1. Extract the ZIP file.
2. Open the extracted `SmartSchedule` folder in IntelliJ IDEA.
3. Allow IntelliJ to load the Maven project.
4. Open `src/main/java/com/smartschedule/Main.java`.
5. Click the green Run arrow next to `main`.

## Run using Maven

From the project folder:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.smartschedule.Main"
```

The CSV file is created in the application's current working directory. Enter a file name such as `timetable.csv` when choosing the export option.

## Notes

- This is a console-based academic project; it does not include a graphical interface.
- No database server, JDBC driver, or database setup is required.
