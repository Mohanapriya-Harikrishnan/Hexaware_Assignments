import java.util.*;

public class Task1 {
    record Registration(String name, int time, int seniority) {}
    public static void main(String[] args) {
        PriorityQueue<Registration> waitlist = new PriorityQueue<>(
            Comparator.comparingInt(Registration::time)
                .thenComparing(Comparator.comparingInt(Registration::seniority).reversed())
                .thenComparing(Registration::name));
        waitlist.add(new Registration("Asha", 1, 2));
        waitlist.add(new Registration("Ram", 2, 4));
        waitlist.add(new Registration("Priya", 1, 3));
        waitlist.add(new Registration("Kavi", 3, 1));
        int availableSeats = 2;
        while (availableSeats > 0 && !waitlist.isEmpty()) {
            System.out.println("Promoted: " + waitlist.poll().name());
            availableSeats--;
        }
        while (!waitlist.isEmpty())
            System.out.println("Waiting: " + waitlist.poll().name());
    }
}
