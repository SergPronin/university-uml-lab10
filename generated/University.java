public class University {
	public final String _name;
	private final Map<String, Employee> _employees = new LinkedHashMap<>();
	private final java.util.Vector<Faculty> _faculties = new ArrayList<>();
	private final Map<Integer, Course> _courses = new LinkedHashMap<>();

	public University(String aName) {
		throw new UnsupportedOperationException();
	}

	public void hireEmployee(Employee aEmployee) {
		throw new UnsupportedOperationException();
	}

	public void addFaculty(Faculty aFaculty) {
		throw new UnsupportedOperationException();
	}

	public void registerCourse(Course aCourse) {
		throw new UnsupportedOperationException();
	}

	public int getNumberOfEmployees() {
		throw new UnsupportedOperationException();
	}

	public String summary() {
		throw new UnsupportedOperationException();
	}
}