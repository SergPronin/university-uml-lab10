import java.time.LocalDate;

public class Project {
	public final String _name;
	public final LocalDate _startingDate;
	public final LocalDate _endDate;
	private final java.util.Vector<Participation> _participants = new ArrayList<>();

	public Project(String aName, LocalDate aStartingDate, LocalDate aEndDate) {
		throw new UnsupportedOperationException();
	}

	public void addParticipation(Participation aParticipation) {
		throw new UnsupportedOperationException();
	}

	public int participantCount() {
		throw new UnsupportedOperationException();
	}
}