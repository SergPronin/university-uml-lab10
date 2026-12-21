import java.util.*;
import java.time.LocalDate;
public class Course {
public final int id, weeklyDuration;
public final String name;
public Course(int id, String name, int weeklyDuration) { if(id<=0 || weeklyDuration<=0) throw new IllegalArgumentException("Invalid course"); this.id=id; this.name=name; this.weeklyDuration=weeklyDuration; }
}
