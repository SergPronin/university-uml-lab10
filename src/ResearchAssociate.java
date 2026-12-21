import java.util.*;
import java.time.LocalDate;
public class ResearchAssociate extends Employee {
public final String field;
private final Set<Institute> institutes = new LinkedHashSet<>();
private final List<Participation> participations = new ArrayList<>();
public ResearchAssociate(String ssn, String name, String email, String field, Institute institute) { super(ssn,name,email); this.field=field; attachToInstitute(institute); }
public void attachToInstitute(Institute institute) { institutes.add(Objects.requireNonNull(institute)); }
public Participation joinProject(Project project, int hours) { Participation participation=new Participation(this,project,hours); project.addParticipation(participation); participations.add(participation); return participation; }
public int instituteCount() { return institutes.size(); }
}
