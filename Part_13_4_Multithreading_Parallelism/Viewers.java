import java.util.*;
import java.util.concurrent.*;

public class Viewers {
    public static void main(String[] args) throws Exception {
        Map<String, Integer> idle = new ConcurrentSkipListMap<>();
        idle.put("Sara", 5);
        idle.put("Adam", 50);
        idle.put("Lina", 70);
        try {
            for (String name : idle.keySet()) {
                if (idle.get(name) > 30) {
                    idle.remove(name);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Oops: " + e);
        }
        System.out.println(idle);
        var service = Executors.newFixedThreadPool(4);
        for (int i = 1; i <= 5; i++) {
            String name = "Guest" + i;
            service.submit(() -> idle.put(name, 0));
        }
        service.shutdown();
        service.awaitTermination(1, TimeUnit.MINUTES);
        System.out.println(idle);
    }
}
