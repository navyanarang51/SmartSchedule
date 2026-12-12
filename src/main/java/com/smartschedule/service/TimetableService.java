
package com.smartschedule.service;

import com.smartschedule.exception.TimetableConflictException;
import com.smartschedule.model.*;
import com.smartschedule.DAO.TimetableDAO;

import java.sql.SQLException;
import java.time.DayOfWeek;
import java.util.*;
import java.util.stream.Collectors;

public class TimetableService {

    private final ArrayList<TimetableEntry> entries = new ArrayList<>();
    private final TimetableDAO dao = new TimetableDAO();

    // Load existing entries from MySQL
    public TimetableService() {
        try {
            entries.addAll(dao.getAllEntries());
        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to load timetable entries.", e
            );
        }
    }

    // Return a copy instead of exposing the internal list
    public ArrayList<TimetableEntry> getEntries() {
        return new ArrayList<>(entries);
    }

    // Check teacher, room and student-group conflicts
    public List<String> findConflicts(
            TimetableEntry candidate, int ignoredId) {

        List<String> conflicts = new ArrayList<>();

        for (TimetableEntry old : entries) {

            if (old.getId() == ignoredId ||
                    old.getDay() != candidate.getDay() ||
                    !candidate.overlaps(old)) {
                continue;
            }

            if (same(old.getTeacher().getId(),
                    candidate.getTeacher().getId())) {

                conflicts.add(
                        "Teacher conflict with entry #" + old.getId()
                );
            }

            if (same(old.getRoom(), candidate.getRoom())) {

                conflicts.add(
                        "Room conflict with entry #" + old.getId()
                );
            }

            if (same(old.getClassGroup(), candidate.getClassGroup())) {

                conflicts.add(
                        "Student-group conflict with entry #" + old.getId()
                );
            }
        }

        return conflicts;
    }

    // ADD entry
    public void add(TimetableEntry e)
            throws TimetableConflictException {

        List<String> conflicts = findConflicts(e, -1);

        if (!conflicts.isEmpty()) {
            throw new TimetableConflictException(
                    String.join("\n", conflicts)
            );
        }

        try {
            int generatedId = dao.insertEntry(e);

            if (generatedId <= 0) {
                throw new RuntimeException(
                        "Database did not generate an entry ID."
                );
            }

            entries.add(e);

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Unable to save timetable entry.", ex
            );
        }
    }

    // UPDATE entry
    public boolean update(int id, TimetableEntry replacement)
            throws TimetableConflictException {

        TimetableEntry old = findById(id);

        if (old == null) {
            return false;
        }

        List<String> conflicts = findConflicts(replacement, id);

        if (!conflicts.isEmpty()) {
            throw new TimetableConflictException(
                    String.join("\n", conflicts)
            );
        }

        replacement.setId(id);

        try {
            boolean updated = dao.updateEntry(replacement);

            if (updated) {
                entries.set(entries.indexOf(old), replacement);
            }

            return updated;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to update timetable entry.", e
            );
        }
    }

    // DELETE entry
    public boolean delete(int id) {

        try {
            boolean deleted = dao.deleteEntry(id);

            if (deleted) {
                entries.removeIf(e -> e.getId() == id);
            }

            return deleted;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to delete timetable entry.", e
            );
        }
    }

    // FIND entry by ID
    public TimetableEntry findById(int id) {
        return GenericLookup.byId(entries, id);
    }

    // SEARCH entries
    public List<TimetableEntry> search(String keyword) {

        String key = keyword.toLowerCase().trim();

        return entries.stream()
                .filter(e ->
                        contains(e.getTeacher().getName(), key)
                                || contains(e.getSubject().getName(), key)
                                || contains(e.getRoom(), key)
                                || contains(e.getClassGroup(), key)
                                || contains(e.getTeacher().getId(), key)
                )
                .collect(Collectors.toList());
    }

    // SORT entries by day and start time
    public List<TimetableEntry> sorted() {

        return entries.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    // GET entries for a particular day
    public List<TimetableEntry> forDay(DayOfWeek day) {

        return entries.stream()
                .filter(e -> e.getDay() == day)
                .sorted()
                .collect(Collectors.toList());
    }

    // GET unique subject names
    public Set<String> uniqueSubjects() {

        return entries.stream()
                .map(e -> e.getSubject().getName())
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    // GROUP entries by teacher
    public Map<String, List<TimetableEntry>> groupedByTeacher() {

        return entries.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getTeacher().getName(),
                        TreeMap::new,
                        Collectors.toList()
                ));
    }

    // Null-safe string comparison
    private boolean same(String first, String second) {

        return first != null && second != null
                && first.equalsIgnoreCase(second);
    }

    // Null-safe search helper
    private boolean contains(String value, String keyword) {

        return value != null
                && value.toLowerCase().contains(keyword);
    }

    // Generic lookup helper
    private static class GenericLookup {

        static TimetableEntry byId(
                List<TimetableEntry> list, int id) {

            for (TimetableEntry e : list) {
                if (e.getId() == id) {
                    return e;
                }
            }

            return null;
        }
    }
}
