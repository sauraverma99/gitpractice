
public class Main {

    public static void main(String[] args) {

        // StudentManager object
        StudentManager manager = new StudentManager();

        // Creating two students
        Student s1 = new Student(101, "Saurav", 18, "CSE", 85.5);
        Student s2 = new Student(102, "Rahul", 19, "CSE", 90.0);

        // Adding students
        manager.addStudent(s1);
        manager.addStudent(s2);

//        // Display all students
//        System.out.println("\n--- All Students ---");
//        manager.displayStudent();
//
//        // Search student by ID
//        System.out.println("\n--- Search Student ---");
//        manager.searchStudentById(101);

        manager.updateStudentById(101, "Lucky", 21, "ECE", 100);
    }
}
