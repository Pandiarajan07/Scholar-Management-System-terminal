import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String DATA_DIR = "data/";

    public static void saveScholars(List<Scholar> list) {
        List<String> lines = new ArrayList<>();
        for (Scholar s : list) lines.add(s.toFileString());
        saveToFile("scholars.txt", lines);
    }

    public static List<Scholar> loadScholars() {
        List<Scholar> list = new ArrayList<>();
        for (String line : loadFromFile("scholars.txt")) {
            Scholar s = Scholar.fromFileString(line);
            if (s != null) list.add(s);
        }
        return list;
    }

    public static void saveMarks(List<AcademicRecord> list) {
        List<String> lines = new ArrayList<>();
        for (AcademicRecord r : list) lines.add(r.toFileString());
        saveToFile("marks.txt", lines);
    }

    public static List<AcademicRecord> loadMarks() {
        List<AcademicRecord> list = new ArrayList<>();
        for (String line : loadFromFile("marks.txt")) {
            AcademicRecord r = AcademicRecord.fromFileString(line);
            if (r != null) list.add(r);
        }
        return list;
    }

    public static void saveAttendance(List<AttendanceRecord> list) {
        List<String> lines = new ArrayList<>();
        for (AttendanceRecord r : list) lines.add(r.toFileString());
        saveToFile("attendance.txt", lines);
    }

    public static List<AttendanceRecord> loadAttendance() {
        List<AttendanceRecord> list = new ArrayList<>();
        for (String line : loadFromFile("attendance.txt")) {
            AttendanceRecord r = AttendanceRecord.fromFileString(line);
            if (r != null) list.add(r);
        }
        return list;
    }

    public static void saveFees(List<FeeRecord> list) {
        List<String> lines = new ArrayList<>();
        for (FeeRecord r : list) lines.add(r.toFileString());
        saveToFile("fees.txt", lines);
    }

    public static List<FeeRecord> loadFees() {
        List<FeeRecord> list = new ArrayList<>();
        for (String line : loadFromFile("fees.txt")) {
            FeeRecord r = FeeRecord.fromFileString(line);
            if (r != null) list.add(r);
        }
        return list;
    }

    private static void saveToFile(String fileName, List<String> lines) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_DIR + fileName))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving " + fileName + ": " + e.getMessage());
        }
    }

    private static List<String> loadFromFile(String fileName) {
        List<String> lines = new ArrayList<>();
        File file = new File(DATA_DIR + fileName);
        if (!file.exists()) return lines;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading " + fileName + ": " + e.getMessage());
        }
        return lines;
    }
}
