import java.util.*;
import java.time.LocalDate;
public class University {
public final String name;
private final Map<String,Employee> employees=new LinkedHashMap<>();
private final List<Faculty> faculties=new ArrayList<>();
private final Map<Integer,Course> courses=new LinkedHashMap<>();
public University(String name) { this.name=name; }
public void hireEmployee(Employee employee) { if(employees.putIfAbsent(employee.ssn,employee)!=null) throw new IllegalArgumentException("Duplicate SSN"); }
public void addFaculty(Faculty faculty) { if(!employees.containsValue(faculty.dean)) throw new IllegalArgumentException("Dean must be employed"); faculties.add(faculty); }
public void registerCourse(Course course) { if(courses.putIfAbsent(course.id,course)!=null) throw new IllegalArgumentException("Duplicate course ID"); }
public int getNumberOfEmployees() { return employees.size(); }
public String summary() { return name+": сотрудников "+getNumberOfEmployees()+", факультетов "+faculties.size()+", курсов "+courses.size(); }
}
