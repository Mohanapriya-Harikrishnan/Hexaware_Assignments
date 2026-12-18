package bank;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
public class Benchmark {
    static long heap(){Runtime r=Runtime.getRuntime();return r.totalMemory()-r.freeMemory();}
    static void run(String name, ExecutorService pool) throws Exception {
        long before=heap(), start=System.nanoTime(); AtomicLong peak=new AtomicLong(before);
        var futures=new java.util.ArrayList<Future<?>>();
        try(pool){for(int i=0;i<10000;i++) futures.add(pool.submit(()->{Thread.sleep(100);peak.accumulateAndGet(heap(),Math::max);return null;}));
        for(var f:futures)f.get();}
        System.out.printf(java.util.Locale.ROOT,"%s,10000,100,%.2f,%.2f,%.2f%n",name,(System.nanoTime()-start)/1e6,before/1048576.0,peak.get()/1048576.0);
    }
    public static void main(String[] args)throws Exception{
        System.out.println("strategy,tasks,delay_ms,elapsed_ms,baseline_heap_mib,sampled_peak_heap_mib");
        if(args.length==0 || args[0].equals("platform"))run("platform_pool_100",Executors.newFixedThreadPool(100));
        if(args.length==0 || args[0].equals("virtual"))run("virtual_per_task",Executors.newVirtualThreadPerTaskExecutor());
    }
}
