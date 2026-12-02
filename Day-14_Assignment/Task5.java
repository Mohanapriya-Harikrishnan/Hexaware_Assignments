import java.util.*;

public class Task5 {
    public static void main(String[] args) {
        int[] scores = {85, 70, 95, 80};
        Arrays.sort(scores);
        System.out.println("Sorted scores: " + Arrays.toString(scores));
        System.out.println("Index of 85: " + Arrays.binarySearch(scores, 85));
        List<String> names = new ArrayList<>(Arrays.asList("Ram", "Asha", "Priya"));
        Collections.sort(names);
        System.out.println("Sorted names: " + names);
        Collections.reverse(names);
        System.out.println("Reversed names: " + names);
        List<String> roster = Collections.unmodifiableList(new ArrayList<>(names));
        System.out.println("Read-only roster: " + roster);
        try {
            roster.add("Kavi");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify the read-only roster");
        }
    }
}
