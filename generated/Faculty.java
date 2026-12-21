public class Faculty {
	public final String _name;
	public final Employee _dean;
	private final java.util.Vector<Institute> _institutes = new ArrayList<>();

	public Faculty(String aName, Employee aDean, Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public void addInstitute(Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public int instituteCount() {
		throw new UnsupportedOperationException();
	}
}