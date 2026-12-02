import java.util.*;

public class Task3 {
    static class Learner implements Comparable<Learner> {
        String name, course;
        int score;
        Learner(String name, String course, int score) {
            this.name = name; this.course = course; this.score = score;
        }
        public int compareTo(Learner other) {
            return name.compareTo(other.name);
        }
    }
    static class RosterComparator implements Comparator<Learner> {
        public int compare(Learner a, Learner b) {
            int result = a.course.compareTo(b.course);
            if (result != 0) return result;
            result = Integer.compare(b.score, a.score);
            if (result != 0) return result;
            return a.name.compareTo(b.name);
        }
    }
    public static void main(String[] args) {
        ArrayList<Learner> list = new ArrayList<>();
        list.add(new Learner("Ram", "SQL", 90));
        list.add(new Learner("Priya", "Java", 85));
        list.add(new Learner("Asha", "Java", 85));
        list.add(new Learner("Kavi", "Java", 95));
        Collections.sort(list);
        System.out.println("Natural order (name):");
        for (Learner l : list) System.out.println(l.name);
        Collections.sort(list, new RosterComparator());
        System.out.println("Final roster:");
        for (Learner l : list)
            System.out.println(l.course + " " + l.score + " " + l.name);
    }
}
