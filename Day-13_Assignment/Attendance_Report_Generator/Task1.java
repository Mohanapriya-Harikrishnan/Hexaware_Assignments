import java.util.*;

class Learner {
    private final String id;
    private final String name;
    Learner(String id, String name) { this.id = id; this.name = name; }
    public boolean equals(Object obj) {
        if (!(obj instanceof Learner)) return false;
        Learner other = (Learner) obj;
        return id.equals(other.id);
    }
    public int hashCode() { return id.hashCode(); }
}

class Course {
    private final String code;
    private final String title;
    Course(String code, String title) { this.code = code; this.title = title; }
    public boolean equals(Object obj) {
        if (!(obj instanceof Course)) return false;
        Course other = (Course) obj;
        return code.equals(other.code);
    }
    public int hashCode() { return code.hashCode(); }
}

public class Task1 {
    public static void main(String[] args) {
        HashMap<Learner, Integer> attendance = new HashMap<>();
        Learner l1 = new Learner("L101", "Asha");
        Learner l2 = new Learner("L101", "Asha");
        attendance.put(l1, 18);
        System.out.println("Same learner: " + l1.equals(l2));
        System.out.println("Same hash code: " + (l1.hashCode() == l2.hashCode()));
        System.out.println("Days present: " + attendance.get(l2));
        HashMap<Course, Integer> sessions = new HashMap<>();
        sessions.put(new Course("C101", "Java"), 20);
        System.out.println("Java sessions: " + sessions.get(new Course("C101", "Java")));
        attendance.put(l2, 19);
        System.out.println("Learner map size: " + attendance.size());
        System.out.println("Updated attendance: " + attendance.get(l1));
    }
}
