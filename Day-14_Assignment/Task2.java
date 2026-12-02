import java.util.*;

public class Task2 {
    record Registration(String learnerId, String course) {}
    public static void main(String[] args) {
        List<Registration> registrations = Arrays.asList(
            new Registration("L101", "Java"), new Registration("L102", "Java"),
            new Registration("L101", "Java"), new Registration("L101", "SQL"),
            new Registration("L102", "Java"));
        HashSet<Registration> unique = new HashSet<>();
        for (Registration r : registrations) {
            if (unique.add(r))
                System.out.println("Accepted: " + r.learnerId() + " " + r.course());
        }
        System.out.println("Duplicates removed: " + (registrations.size() - unique.size()));
    }
}
