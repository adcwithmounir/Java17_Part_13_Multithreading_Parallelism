import java.util.concurrent.*;

public class HomePage {

    static String load(String part) throws Exception {
        Thread.sleep(1000);
        return part + " ready";
    }

    public static void main(String[] args) throws Exception {
        long start = System.currentTimeMillis();
        ExecutorService service = Executors.newFixedThreadPool(3);
        try {
            Future<String> top = service.submit(() -> load("Top 10"));
            Future<String> again = service.submit(() -> load("Watch again"));
            Future<String> fresh = service.submit(() -> load("New movies"));
            System.out.println("Loading the page");
            System.out.println(top.get(200, TimeUnit.MILLISECONDS));
            System.out.println(again.get());
            System.out.println(fresh.get());
        } catch (TimeoutException e) { System.out.println("Too slow"); } finally {
            service.shutdown();
        }
        long time = System.currentTimeMillis() - start;
        System.out.println("Seconds: " + time / 1000);
    }
}
