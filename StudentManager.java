import java.util.ArrayList;
import java.util.Comparator;

public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        students = FileManager.loadStudents();
    }

    public boolean addStudent(int id, String name, double marks) {

        for (Student s : students) {

            if (s.getId() == id) {
                return false;
            }
        }

        students.add(new Student(id, name, marks));

        FileManager.saveStudents(students);

        return true;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student searchStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    public boolean updateStudent(int id, String name, double marks) {

        Student s = searchStudent(id);

        if (s == null) {
            return false;
        }

        s.setName(name);
        s.setMarks(marks);

        FileManager.saveStudents(students);

        return true;
    }

    public boolean deleteStudent(int id) {

        Student s = searchStudent(id);

        if (s == null) {
            return false;
        }

        students.remove(s);

        FileManager.saveStudents(students);

        return true;
    }

    public void sortByName() {

        students.sort(
                Comparator.comparing(
                        Student::getName,
                        String.CASE_INSENSITIVE_ORDER
                )
        );

        FileManager.saveStudents(students);
    }

    public void sortByMarks() {

        students.sort(
                Comparator.comparingDouble(
                        Student::getMarks
                ).reversed()
        );

        FileManager.saveStudents(students);
    }
}