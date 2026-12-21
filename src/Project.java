import java.util.*;
import java.time.LocalDate;
public class Project {
public final String name;
public final LocalDate startingDate, endDate;
private final List<Participation> participants=new ArrayList<>();
public Project(String name, LocalDate startingDate, LocalDate endDate) { if(endDate.isBefore(startingDate)) throw new IllegalArgumentException("Invalid dates"); this.name=name; this.startingDate=startingDate; this.endDate=endDate; }
public void addParticipation(Participation participation) { if(participation.project!=this) throw new IllegalArgumentException("Wrong project"); if(participants.stream().anyMatch(p -> p.researcher==participation.researcher)) throw new IllegalArgumentException("Already participating"); participants.add(participation); }
public int participantCount() { return participants.size(); }
}
