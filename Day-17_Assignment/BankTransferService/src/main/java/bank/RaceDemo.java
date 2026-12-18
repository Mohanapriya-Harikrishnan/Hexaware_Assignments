package bank;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
public class RaceDemo {
    long unsafe=10000, safe=10000;
    AtomicLong atomic=new AtomicLong(10000);
    synchronized void withdraw(){safe-=2000;}
    public static void main(String[] args) throws Exception {
        RaceDemo a=new RaceDemo();
        CyclicBarrier barrier=new CyclicBarrier(2);
        Runnable task=()->{long old=a.unsafe;
            try {barrier.await();} catch(Exception e){throw new RuntimeException(e);}
            a.unsafe=old-2000; a.withdraw(); a.atomic.addAndGet(-2000);
        };
        Thread t1=new Thread(task), t2=new Thread(task);
        t1.start();t2.start();t1.join();t2.join();
        System.out.println("Expected: 6000");
        System.out.println("Unsafe: "+a.unsafe);
        System.out.println("Synchronized: "+a.safe);
        System.out.println("AtomicLong: "+a.atomic.get());
        if(a.unsafe!=8000 || a.safe!=6000 || a.atomic.get()!=6000) throw new AssertionError();
    }
}
