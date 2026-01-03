package synchronization;

public class SyncMain {
    public static void main(String[] args) {

        System.out.println("Initial Counter: " + SyncCounter.count);

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                SyncCounter.incrementCounter();
            }
        });


        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                SyncCounter.incrementCounter();
            }
        });


        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
            System.out.println("Final Counter: " + SyncCounter.count);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
