import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort By Name");
            System.out.println("7. Sort By Marks");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid Input!");
                continue;
            }

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        if (marks < 0 || marks > 100) {
                            System.out.println("Marks must be between 0 and 100.");
                            break;
                        }

                        boolean added = manager.addStudent(id, name, marks);

                        if (added) {
                            System.out.println("Student Added Successfully!");
                        } else {
                            System.out.println("Student ID Already Exists!");
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid Data Entered!");
                    }

                    break;

                case 2:

                    if (manager.getAllStudents().isEmpty()) {
                        System.out.println("No Students Found!");
                    } else {

                        System.out.println("\n------ Student Records ------");

                        for (Student s : manager.getAllStudents()) {

                            System.out.println(
                                    "ID: " + s.getId()
                                            + " | Name: " + s.getName()
                                            + " | Marks: " + s.getMarks());
                        }
                    }

                    break;

                case 3:

                    try {

                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        Student s = manager.searchStudent(id);

                        if (s == null) {
                            System.out.println("Student Not Found!");
                        } else {

                            System.out.println("\nStudent Found:");
                            System.out.println(
                                    "ID: " + s.getId()
                                            + " | Name: " + s.getName()
                                            + " | Marks: " + s.getMarks());
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                    }

                    break;

                case 4:

                    try {

                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        boolean updated =
                                manager.updateStudent(id, name, marks);

                        if (updated) {
                            System.out.println("Student Updated Successfully!");
                        } else {
                            System.out.println("Student Not Found!");
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                    }

                    break;

                case 5:

                    try {

                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        boolean deleted = manager.deleteStudent(id);

                        if (deleted) {
                            System.out.println("Student Deleted Successfully!");
                        } else {
                            System.out.println("Student Not Found!");
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                    }

                    break;

                case 6:

                    manager.sortByName();
                    System.out.println("Students Sorted By Name!");
                    break;

                case 7:

                    manager.sortByMarks();
                    System.out.println("Students Sorted By Marks!");
                    break;

                case 8:

                    System.out.println("Thank You For Using The System!");
                    sc.close();
                    System.exit(0);
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}