
package com.smartschedule;

import com.smartschedule.exception.TimetableConflictException;
import com.smartschedule.file.CSVHandler;
import com.smartschedule.model.*;
import com.smartschedule.service.TimetableService;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final TimetableService service = new TimetableService();

    public static void main(String[] args) {

        System.out.println("\n========== SMARTSCHEDULE ==========");
        System.out.println("Database connected successfully!");
        System.out.println("Timetable entries are stored in MySQL.");

        boolean running = true;

        while (running) {

            showMenu();

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {

                    case 1 -> addEntry();

                    case 2 -> displayEntries(service.sorted());

                    case 3 -> updateEntry();

                    case 4 -> deleteEntry();

                    case 5 -> searchEntries();

                    case 6 -> showFreeSlots();

                    case 7 -> exportCsv();

                    case 0 -> {
                        running = false;
                        System.out.println("Thank you for using SmartSchedule!");
                    }

                    default -> System.out.println(
                            "Please choose an option from 0 to 7."
                    );
                }

            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");

            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid input: " + ex.getMessage());

            } catch (TimetableConflictException ex) {
                System.out.println(
                        "Cannot save this entry:\n" + ex.getMessage()
                );

            } catch (IOException ex) {
                System.out.println("File error: " + ex.getMessage());

            } catch (RuntimeException ex) {
                System.out.println("Application error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }

        sc.close();
    }

    private static void showMenu() {

        System.out.println("\n========== SMARTSCHEDULE ==========");
        System.out.println("1. Add timetable entry");
        System.out.println("2. View timetable");
        System.out.println("3. Update timetable entry");
        System.out.println("4. Delete timetable entry");
        System.out.println("5. Search timetable");
        System.out.println("6. Find free slots");
        System.out.println("7. Export timetable to CSV");
        System.out.println("0. Exit");

        System.out.print("Enter choice: ");
    }

    private static TimetableEntry readEntry(int id) {

        System.out.print("Teacher name: ");
        String teacherName = required();

        System.out.print("Teacher ID: ");
        String teacherId = required();

        System.out.print("Department: ");
        String department = required();

        System.out.print("Subject name: ");
        String subjectName = required();

        System.out.print("Subject code: ");
        String subjectCode = required();

        System.out.print("Student group: ");
        String group = required();

        System.out.print("Room: ");
        String room = required();

        System.out.print("Day (MONDAY to SUNDAY): ");
        DayOfWeek day = DayOfWeek.valueOf(
                required().toUpperCase()
        );

        System.out.print("Start time (HH:mm): ");
        LocalTime start = LocalTime.parse(required());

        System.out.print("End time (HH:mm): ");
        LocalTime end = LocalTime.parse(required());

        if (!start.isBefore(end)) {
            throw new IllegalArgumentException(
                    "End time must be later than start time."
            );
        }

        Teacher teacher = new Teacher(
                teacherName, teacherId, department
        );

        Subject subject = new Subject(
                subjectName, subjectCode
        );

        return new TimetableEntry(
                id, teacher, subject, group, room,
                day, start, end
        );
    }

    private static String required() {

        String value = sc.nextLine().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException(
                    "This field cannot be empty."
            );
        }

        return value;
    }

    private static void addEntry()
            throws TimetableConflictException {

        TimetableEntry entry = readEntry(0);

        service.add(entry);

        System.out.println(
                "Timetable entry added successfully. ID: "
                        + entry.getId()
        );
    }

    private static void updateEntry()
            throws TimetableConflictException {

        System.out.print("Enter the ID to update: ");
        int id = Integer.parseInt(required());

        if (service.findById(id) == null) {
            System.out.println("No entry found with that ID.");
            return;
        }

        TimetableEntry replacement = readEntry(id);

        if (service.update(id, replacement)) {
            System.out.println(
                    "Timetable entry updated successfully."
            );
        }
    }

    private static void deleteEntry() {

        System.out.print("Enter the ID to delete: ");
        int id = Integer.parseInt(required());

        System.out.println(
                service.delete(id)
                        ? "Entry deleted successfully."
                        : "Entry not found."
        );
    }

    private static void searchEntries() {

        System.out.print(
                "Enter teacher, subject, room, group or teacher ID: "
        );

        List<TimetableEntry> results =
                service.search(required());

        if (results.isEmpty()) {
            System.out.println(
                    "No matching timetable entries found."
            );
        } else {
            displayEntries(results);
        }
    }

    private static void showFreeSlots() {

        System.out.print("Enter student group: ");
        String group = required();

        System.out.print("Enter day (MONDAY to SUNDAY): ");
        DayOfWeek day = DayOfWeek.valueOf(
                required().toUpperCase()
        );

        LocalTime cursor = LocalTime.of(9, 0);
        LocalTime finish = LocalTime.of(17, 0);

        boolean found = false;

        for (TimetableEntry entry : service.forDay(day)) {

            if (!entry.getClassGroup().equalsIgnoreCase(group)) {
                continue;
            }

            if (cursor.isBefore(entry.getStart())) {
                System.out.println(
                        "Free slot: " + cursor + " - " + entry.getStart()
                );

                found = true;
            }

            if (entry.getEnd().isAfter(cursor)) {
                cursor = entry.getEnd();
            }
        }

        if (cursor.isBefore(finish)) {
            System.out.println(
                    "Free slot: " + cursor + " - " + finish
            );

            found = true;
        }

        if (!found) {
            System.out.println(
                    "No free slots found between 09:00 and 17:00."
            );
        }
    }

    private static void exportCsv() throws IOException {

        System.out.print(
                "Enter CSV file name (example: timetable.csv): "
        );

        String fileName = required();

        CSVHandler.exportEntries(
                service.sorted(), fileName
        );

        System.out.println(
                "Timetable exported to: " + fileName
        );
    }

    private static void displayEntries(
            List<TimetableEntry> entries) {

        if (entries.isEmpty()) {
            System.out.println(
                    "No timetable entries available."
            );
            return;
        }

        entries.forEach(System.out::println);
    }
}
