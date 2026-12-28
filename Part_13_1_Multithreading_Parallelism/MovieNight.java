public class MovieNight {
    static int loaded = 0;

    static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            System.out.println("Awake");
        }
    }

    static void load() {
        while (loaded < 100) {
            pause(300);
            loaded += 25;
            System.out.println("Loaded " + loaded);
        }
    }

    public static void main(String[] args) {
        Thread viewer = Thread.currentThread();
        Thread loader = new Thread(() -> {
            load();
            viewer.interrupt();
        });
        System.out.println(loader.getState());
        loader.start();
        System.out.println("Here is the trailer");
        while (loaded < 100) {
            System.out.println("Please wait");
            pause(500);
        }
        System.out.println("Enjoy the movie");
    }
}
