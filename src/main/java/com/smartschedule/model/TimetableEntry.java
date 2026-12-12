package com.smartschedule.model;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class TimetableEntry implements Comparable<TimetableEntry> {
    private int id;
    private final Teacher teacher;
    private final Subject subject;
    private final String classGroup;
    private final String room;
    private final DayOfWeek day;
    private final LocalTime start;
    private final LocalTime end;

    public TimetableEntry(int id, Teacher teacher, Subject subject, String classGroup,
                          String room, DayOfWeek day, LocalTime start, LocalTime end) {
        if (teacher == null || subject == null || day == null || start == null || end == null)
            throw new IllegalArgumentException("Timetable fields cannot be empty.");
        if (!start.isBefore(end)) throw new IllegalArgumentException("End time must be after start time.");
        this.id = id; this.teacher = teacher; this.subject = subject;
        this.classGroup = classGroup; this.room = room; this.day = day;
        this.start = start; this.end = end;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Teacher getTeacher() { return teacher; }
    public Subject getSubject() { return subject; }
    public String getClassGroup() { return classGroup; }
    public String getRoom() { return room; }
    public DayOfWeek getDay() { return day; }
    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }

    public boolean overlaps(TimetableEntry other) {
        return start.isBefore(other.end) && end.isAfter(other.start);
    }

    @Override
    public int compareTo(TimetableEntry other) {
        int dayCompare = day.compareTo(other.day);
        return dayCompare != 0 ? dayCompare : start.compareTo(other.start);
    }

    @Override
    public String toString() {
        return String.format("#%d | %-9s | %s-%s | %-16s | Teacher: %-15s | Group: %-8s | Room: %s",
                id, day, start, end, subject, teacher.getName(), classGroup, room);
    }
}
