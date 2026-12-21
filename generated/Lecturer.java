public class Lecturer extends ResearchAssociate {
	private final java.util.Vector<Course> _courses = new LinkedHashSet<>();

	public Lecturer(String aSsn, String aName, String aEmail, String aField, Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public void teachCourse(Course aCourse) {
		throw new UnsupportedOperationException();
	}

	public int courseCount() {
		throw new UnsupportedOperationException();
	}
}