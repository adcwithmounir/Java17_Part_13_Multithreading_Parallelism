import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class ViewCounter {
    static int views = 0;

    static synchronized void add() {
        views++;
    }

    public static void main(String[] args) throws Exception {
        var service = Executors.newFixedThreadPool(4);
        for (int w = 0; w < 4; w++) {
            service.submit(() -> {
                for (int i = 0; i < 50_000; i++) {
                    add();
                }
            });
        }
        service.shutdown();
        service.awaitTermination(1, TimeUnit.MINUTES);
        System.out.println("Views: " + views);
    }
}
