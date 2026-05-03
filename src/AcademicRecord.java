public class AcademicRecord {
    private String scholarId;
    private double mark1, mark2, mark3;
    private double total;
    private double average;
    private String grade;

    public AcademicRecord(String scholarId, double mark1, double mark2, double mark3) {
        this.scholarId = scholarId;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
        this.total = mark1 + mark2 + mark3;
        this.average = total / 3.0;
        this.grade = calculateGrade(average);
    }

    private String calculateGrade(double avg) {
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }

    public String getScholarId() { return scholarId; }
    public double getTotal() { return total; }
    public double getAverage() { return average; }
    public String getGrade() { return grade; }

    public String toFileString() {
        return scholarId + "," + mark1 + "," + mark2 + "," + mark3 + "," + total + "," + average + "," + grade;
    }

    public static AcademicRecord fromFileString(String data) {
        String[] p = data.split(",");
        if (p.length == 7) {
            return new AcademicRecord(p[0], Double.parseDouble(p[1]), Double.parseDouble(p[2]), Double.parseDouble(p[3]));
        }
        return null;
    }
}
