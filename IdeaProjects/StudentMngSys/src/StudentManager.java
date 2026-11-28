import javax.xml.namespace.QName;

public class StudentManager {
    private Student[] students = new Student[10];
    private int count = 0;

    public void addStudent(Student student) {
        if (count < students.length) {
            students[count] = student;
            count++;
            System.out.println("Student Added");
        } else {
            System.out.println("Student Limit Reached");
        }
    }

    public void displayStudent() {
        for (int i = 0; i < count; i++) {
            System.out.println(students[i]);
        }
    }

    public void searchStudentById(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                System.out.println(students[i]);
                return;
            }
        }
        System.out.println("Student Not Found");
    }
    public void updateStudentById(int id, String name, int age, String course, int marks){
        for (int i=0; i<count; i++)
        {
            if (id==students[i].getId()){ 
                students[i].setName(name);
                students[i].setAge(age);
                students[i].setCourse(course);
                students[i].setMarks(marks);
            }
        }
        System.out.println("NOT FOUND");
    }
}


