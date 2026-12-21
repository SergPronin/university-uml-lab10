import java.util.*;
import java.time.LocalDate;
public class Faculty {
public final String name;
public final Employee dean;
private final List<Institute> institutes=new ArrayList<>();
public Faculty(String name, Employee dean, Institute institute) { this.name=name; this.dean=Objects.requireNonNull(dean); addInstitute(institute); }
public void addInstitute(Institute institute) { institutes.add(Objects.requireNonNull(institute)); }
public int instituteCount() { return institutes.size(); }
}
