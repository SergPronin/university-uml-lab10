import java.util.*;
import java.time.LocalDate;
public class Participation {
public final ResearchAssociate researcher;
public final Project project;
public final int hours;
public Participation(ResearchAssociate researcher, Project project, int hours) { if(hours<=0) throw new IllegalArgumentException("Hours must be positive"); this.researcher=Objects.requireNonNull(researcher); this.project=Objects.requireNonNull(project); this.hours=hours; }
}
