import java.util.List;

public class Posters {
    static String resize(String movie) {
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        return movie + " is ready";
    }

    public static void main(String[] args) {
        List<String> movies = List.of("Dune", "Heat", "Up", "Jaws");
        long start = System.currentTimeMillis();
        movies.parallelStream()
            .map(m -> resize(m))
            .forEachOrdered(System.out::println);
        long time = System.currentTimeMillis() - start;
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println(time + " ms, " + cores + " processors");
    }
}
