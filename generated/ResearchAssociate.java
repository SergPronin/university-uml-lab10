public class ResearchAssociate extends Employee {
	public final String _field;
	private final java.util.Vector<Institute> _institutes = new LinkedHashSet<>();
	private final java.util.Vector<Participation> _participations = new ArrayList<>();

	public ResearchAssociate(String aSsn, String aName, String aEmail, String aField, Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public void attachToInstitute(Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public Participation joinProject(Project aProject, int aHours) {
		throw new UnsupportedOperationException();
	}

	public int instituteCount() {
		throw new UnsupportedOperationException();
	}
}