import java.util.Arrays;

public class StudentTest {

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student(30, "Dana", "Levi", 85);
        students[1] = new Student(10, "Noa", "Cohen", 92);
        students[2] = new Student(50, "Avi", "Levi", 78);
        students[3] = new Student(20, "Maya", "Bar", 95);
        students[4] = new Student(40, "Yoni", "Amar", 88);

// sort by id
        Arrays.sort(students);

        System.out.println("Sorted by id:");

        printStudents(students);

// sort by highest grade
        Arrays.sort(students, new CompareByGrade());

        System.out.println("Sorted by grade:");

        printStudents(students);


// sort by last name
        Arrays.sort(students, new CompareByLastName());

        System.out.println("Sorted by last name:");

        printStudents(students);

// sort by name length
        Arrays.sort(students, new CompareByNameLength());

        System.out.println("Sorted by name length:");

        printStudents(students);
    }

    public static void printStudents(Student[] students) {

        for (Student s : students) {

            System.out.println(s);
        }

        System.out.println();
    }

}
