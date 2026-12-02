public class Task5 {
    public static void main(String[] args) throws InterruptedException {
        String text = "Attendance";
        text.concat(" Report");
        System.out.println("Original String: " + text);
        String changed = text.concat(" Report");
        System.out.println("New String: " + changed);
        StringBuilder builder = new StringBuilder("Attendance");
        builder.append(" Report");
        System.out.println("StringBuilder: " + builder);
        StringBuffer buffer = new StringBuffer();
        Runnable work = () -> {
            for (int i = 0; i < 1000; i++) buffer.append("P");
        };
        Thread t1 = new Thread(work);
        Thread t2 = new Thread(work);
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("StringBuffer expected length: 2000");
        System.out.println("StringBuffer actual length: " + buffer.length());
        System.out.println("Shared StringBuilder is unsafe without synchronization.");
    }
}
