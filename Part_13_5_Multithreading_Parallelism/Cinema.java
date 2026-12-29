public class Cinema {
    enum Seat { A1, A2 }

    static void pause(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { }
    }

    static void book(String who, Seat first, Seat second) {
        Seat low = first.compareTo(second) < 0 ? first : second;
        Seat high = low == first ? second : first;
        synchronized (low) {
            System.out.println(who + " has " + low);
            pause(300);
            synchronized (high) {
                System.out.println(who + " booked both");
            }
        }
    }

    public static void main(String[] args) {
        Thread sara = new Thread(() -> book("Sara", Seat.A1, Seat.A2));
        Thread adam = new Thread(() -> book("Adam", Seat.A2, Seat.A1));
        sara.setDaemon(true);
        adam.setDaemon(true);
        sara.start();
        adam.start();
        pause(1000);
        System.out.println("Sara: " + sara.getState());
        System.out.println("Adam: " + adam.getState());
    }
}
