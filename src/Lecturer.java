import java.util.*;
import java.time.LocalDate;
public class Lecturer extends ResearchAssociate {
private final Set<Course> courses = new LinkedHashSet<>();
public Lecturer(String ssn, String name, String email, String field, Institute institute) { super(ssn,name,email,field,institute); }
public void teachCourse(Course course) { courses.add(Objects.requireNonNull(course)); }
public int courseCount() { return courses.size(); }
}
