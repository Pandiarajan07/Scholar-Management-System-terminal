import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ScholarService service = new ScholarService();

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            int choice = getIntInput("Choose an option: ");

            switch (choice) {
                case 1 -> addScholar();
                case 2 -> viewScholars();
                case 3 -> searchScholar();
                case 4 -> updateScholar();
                case 5 -> deleteScholar();
                case 6 -> addMarks();
                case 7 -> viewMarks();
                case 8 -> attendance();
                case 9 -> feeManagement();
                case 10 -> {
                    System.out.println("Exiting system. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n========= SCHOLAR MANAGEMENT SYSTEM =========");
        System.out.println("1. Add Scholar");
        System.out.println("2. View Scholars");
        System.out.println("3. Search Scholar");
        System.out.println("4. Update Scholar");
        System.out.println("5. Delete Scholar");
        System.out.println("6. Add Marks (3 Subjects)");
        System.out.println("7. View Academic Results");
        System.out.println("8. Attendance");
        System.out.println("9. Fee Management");
        System.out.println("10. Exit");
        System.out.println("=============================================");
    }

    private static void addScholar() {
        System.out.println("\n--- Add New Scholar ---");
        String id = getStringInput("Enter ID: ");
        String name = getStringInput("Enter Name: ");
        String dept = getStringInput("Enter Department: ");
        String course = getStringInput("Enter Course: ");
        String year = getStringInput("Enter Year: ");
        String phone = getStringInput("Enter Phone: ");

        service.addScholar(new Scholar(id, name, dept, course, year, phone));
        System.out.println("Scholar added successfully!");
    }

    private static void viewScholars() {
        List<Scholar> list = service.getAllScholars();
        if (list.isEmpty()) {
            System.out.println("No scholars found.");
        } else {
            System.out.println("\n--- All Scholars ---");
            for (Scholar s : list) s.displayInfo();
        }
    }

    private static void searchScholar() {
        String id = getStringInput("Enter Scholar ID to search: ");
        Scholar s = service.findScholarById(id);
        if (s != null) s.displayInfo();
        else System.out.println("Scholar not found.");
    }

    private static void updateScholar() {
        String id = getStringInput("Enter Scholar ID to update: ");
        Scholar s = service.findScholarById(id);
        if (s != null) {
            String name = getStringInput("Enter New Name: ");
            String dept = getStringInput("Enter New Dept: ");
            String course = getStringInput("Enter New Course: ");
            String year = getStringInput("Enter New Year: ");
            String phone = getStringInput("Enter New Phone: ");
            service.updateScholar(id, name, dept, course, year, phone);
            System.out.println("Scholar updated successfully!");
        } else {
            System.out.println("Scholar not found.");
        }
    }

    private static void deleteScholar() {
        String id = getStringInput("Enter Scholar ID to delete: ");
        if (service.deleteScholar(id)) {
            System.out.println("Scholar deleted successfully!");
        } else {
            System.out.println("Scholar not found.");
        }
    }

    private static void addMarks() {
        String id = getStringInput("Enter Scholar ID: ");
        if (service.findScholarById(id) == null) {
            System.out.println("Scholar not found.");
            return;
        }
        System.out.println("Enter marks for 3 subjects (0-100):");
        double m1 = getDoubleInput("Subject 1: ");
        double m2 = getDoubleInput("Subject 2: ");
        double m3 = getDoubleInput("Subject 3: ");
        service.addMarks(id, m1, m2, m3);
        System.out.println("Marks added and calculated successfully!");
    }

    private static void viewMarks() {
        String id = getStringInput("Enter Scholar ID: ");
        AcademicRecord r = service.getMarks(id);
        if (r != null) {
            System.out.println("\n--- Academic Report for " + id + " ---");
            System.out.println("Total Marks: " + r.getTotal());
            System.out.printf("Average    : %.2f%n", r.getAverage());
            System.out.println("Grade      : " + r.getGrade());
        } else {
            System.out.println("No academic record found.");
        }
    }

    private static void attendance() {
        String id = getStringInput("Enter Scholar ID: ");
        if (service.findScholarById(id) == null) {
            System.out.println("Scholar not found.");
            return;
        }
        int present = getIntInput("Enter Days Present: ");
        int total = getIntInput("Enter Total Days: ");
        service.markAttendance(id, present, total);
        System.out.printf("Attendance: %.2f%%%n", service.getAttendance(id).getPercentage());
    }

    private static void feeManagement() {
        String id = getStringInput("Enter Scholar ID: ");
        if (service.findScholarById(id) == null) {
            System.out.println("Scholar not found.");
            return;
        }
        double total = getDoubleInput("Enter Total Fee: ");
        double paid = getDoubleInput("Enter Paid Amount: ");
        service.addFeeDetails(id, total, paid);
        FeeRecord f = service.getFee(id);
        System.out.println("Balance Amount: " + f.getBalance());
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a decimal number.");
            }
        }
    }
}
