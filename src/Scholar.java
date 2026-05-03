/**
 * Scholar class demonstrating Inheritance and Polymorphism.
 */
public class Scholar extends Person {
    private String id;
    private String department;
    private String course;
    private String year;

    public Scholar(String id, String name, String department, String course, String year, String phone) {
        super(name, phone);
        this.id = id;
        this.department = department;
        this.course = course;
        this.year = year;
    }

    // Encapsulation
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    @Override
    public void displayInfo() {
        System.out.printf("ID: %-10s | Name: %-20s | Dept: %-10s | Course: %-10s | Year: %-5s | Phone: %s%n",
                          id, name, department, course, year, phone);
    }

    /**
     * For file storage: ID,Name,Department,Course,Year,Phone
     */
    public String toFileString() {
        return String.join(",", id, name, department, course, year, phone);
    }

    public static Scholar fromFileString(String data) {
        String[] p = data.split(",");
        if (p.length == 6) {
            return new Scholar(p[0], p[1], p[2], p[3], p[4], p[5]);
        }
        return null;
    }
}
