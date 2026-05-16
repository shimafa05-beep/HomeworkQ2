import java.util.Comparator;

public class CompareByNameLength implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        int length1 = s1.getFirstName().length() + s1.getLastName().length();
        int length2 = s2.getFirstName().length() + s2.getLastName().length();
        return length1 - length2;
    }
}
