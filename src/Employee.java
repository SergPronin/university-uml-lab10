import java.util.*;
import java.time.LocalDate;
public abstract class Employee {
public final String ssn, name, email;
public Employee(String ssn, String name, String email) { this.ssn=ssn; this.name=name; this.email=email; }
}
