public class AttendanceRecord {
    private String scholarId;
    private int daysPresent;
    private int totalDays;

    public AttendanceRecord(String scholarId, int daysPresent, int totalDays) {
        this.scholarId = scholarId;
        this.daysPresent = daysPresent;
        this.totalDays = totalDays;
    }

    public double getPercentage() {
        if (totalDays == 0) return 0;
        return (double) daysPresent / totalDays * 100;
    }

    public String getScholarId() { return scholarId; }
    public int getDaysPresent() { return daysPresent; }
    public int getTotalDays() { return totalDays; }

    public String toFileString() {
        return scholarId + "," + daysPresent + "," + totalDays;
    }

    public static AttendanceRecord fromFileString(String data) {
        String[] p = data.split(",");
        if (p.length == 3) {
            return new AttendanceRecord(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]));
        }
        return null;
    }
}
