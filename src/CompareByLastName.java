import java.util.Comparator;

public class CompareByLastName implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        int result = s1.getLastName().compareTo(s2.getLastName());
        if (result == 0) {
            result = s1.getFirstName().compareTo(s2.getFirstName());
        }
        return result;
    }
}
