import java.util.*;

public class ScholarService {
    private Map<String, Scholar> scholarMap; // Fast lookup
    private List<AcademicRecord> marks;
    private List<AttendanceRecord> attendance;
    private List<FeeRecord> fees;

    public ScholarService() {
        this.scholarMap = new HashMap<>();
        List<Scholar> loadedScholars = FileHandler.loadScholars();
        for (Scholar s : loadedScholars) {
            scholarMap.put(s.getId().toLowerCase(), s);
        }

        this.marks = new ArrayList<>(FileHandler.loadMarks());
        this.attendance = new ArrayList<>(FileHandler.loadAttendance());
        this.fees = new ArrayList<>(FileHandler.loadFees());
    }

    // --- Scholar Management ---

    public void addScholar(Scholar s) {
        scholarMap.put(s.getId().toLowerCase(), s);
        saveScholars();
    }

    public List<Scholar> getAllScholars() {
        return new ArrayList<>(scholarMap.values());
    }

    public Scholar findScholarById(String id) {
        return scholarMap.get(id.toLowerCase());
    }

    public boolean updateScholar(String id, String name, String dept, String course, String year, String phone) {
        Scholar s = findScholarById(id);
        if (s != null) {
            s.setName(name);
            s.setDepartment(dept);
            s.setCourse(course);
            s.setYear(year);
            s.setPhone(phone);
            saveScholars();
            return true;
        }
        return false;
    }

    public boolean deleteScholar(String id) {
        if (scholarMap.containsKey(id.toLowerCase())) {
            scholarMap.remove(id.toLowerCase());
            saveScholars();
            return true;
        }
        return false;
    }

    private void saveScholars() {
        FileHandler.saveScholars(new ArrayList<>(scholarMap.values()));
    }

    // --- Academic Management (Refined) ---

    public void addMarks(String id, double m1, double m2, double m3) {
        marks.removeIf(r -> r.getScholarId().equalsIgnoreCase(id));
        marks.add(new AcademicRecord(id, m1, m2, m3));
        FileHandler.saveMarks(marks);
    }

    public AcademicRecord getMarks(String id) {
        for (AcademicRecord r : marks) {
            if (r.getScholarId().equalsIgnoreCase(id)) return r;
        }
        return null;
    }

    // --- Attendance & Fee (Unchanged but integrated) ---

    public void markAttendance(String id, int present, int total) {
        attendance.removeIf(r -> r.getScholarId().equalsIgnoreCase(id));
        attendance.add(new AttendanceRecord(id, present, total));
        FileHandler.saveAttendance(attendance);
    }

    public AttendanceRecord getAttendance(String id) {
        for (AttendanceRecord r : attendance) {
            if (r.getScholarId().equalsIgnoreCase(id)) return r;
        }
        return null;
    }

    public void addFeeDetails(String id, double total, double paid) {
        fees.removeIf(r -> r.getScholarId().equalsIgnoreCase(id));
        fees.add(new FeeRecord(id, total, paid));
        FileHandler.saveFees(fees);
    }

    public FeeRecord getFee(String id) {
        for (FeeRecord r : fees) {
            if (r.getScholarId().equalsIgnoreCase(id)) return r;
        }
        return null;
    }
}
