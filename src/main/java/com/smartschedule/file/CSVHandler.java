
package com.smartschedule.file;

import com.smartschedule.model.TimetableEntry;

import java.io.*;
import java.util.List;

public class CSVHandler {

    // Export timetable entries to CSV
    public static void exportEntries(
            List<TimetableEntry> entries,
            String fileName
    ) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            writer.write(
                    "id,day,start,end,subject,subjectCode,teacher," +
                            "teacherId,department,group,room"
            );

            writer.newLine();

            for (TimetableEntry e : entries) {

                String[] values = {
                        String.valueOf(e.getId()),
                        e.getDay().name(),
                        e.getStart().toString(),
                        e.getEnd().toString(),
                        e.getSubject().getName(),
                        e.getSubject().getCode(),
                        e.getTeacher().getName(),
                        e.getTeacher().getId(),
                        e.getTeacher().getDepartment(),
                        e.getClassGroup(),
                        e.getRoom()
                };

                StringBuilder row = new StringBuilder();

                for (int i = 0; i < values.length; i++) {

                    if (i > 0) {
                        row.append(",");
                    }

                    row.append(escapeCSV(values[i]));
                }

                writer.write(row.toString());
                writer.newLine();
            }
        }
    }

    // Handle commas, quotes and special characters
    private static String escapeCSV(String value) {

        if (value == null) {
            return "";
        }

        if (value.contains(",") ||
                value.contains("\"") ||
                value.contains("\n") ||
                value.contains("\r")) {

            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }

        return value;
    }

    // Preview exported CSV file
    public static void previewFile(String fileName)
            throws IOException {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
