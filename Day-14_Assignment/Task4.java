import java.util.*;

public class Task4 {
    record Learner(String id, String name, int score) {}
    static class Course {
        int capacity;
        Course(int capacity) { this.capacity = capacity; }
    }
    static class OnlineCourse extends Course {
        OnlineCourse(int capacity) { super(capacity); }
    }
    static int totalCapacity(List<? extends Course> courses) {
        int total = 0;
        for (Course c : courses) total += c.capacity;
        return total;
    }
    public static void main(String[] args) {
        TreeSet<Learner> learners = new TreeSet<>(
            Comparator.comparingInt(Learner::score).reversed()
                .thenComparing(Learner::id).thenComparing(Learner::name));
        learners.add(new Learner("L101", "Asha", 85));
        learners.add(new Learner("L102", "Ram", 95));
        learners.add(new Learner("L103", "Priya", 85));
        for (Learner l : learners)
            System.out.println(l.name() + " " + l.score());
        List<Course> courses = Arrays.asList(new Course(20), new Course(30));
        List<OnlineCourse> online = Arrays.asList(new OnlineCourse(40), new OnlineCourse(50));
        System.out.println("Course capacity: " + totalCapacity(courses));
        System.out.println("Online capacity: " + totalCapacity(online));
    }
}
