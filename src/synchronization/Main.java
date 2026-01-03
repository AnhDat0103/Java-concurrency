package synchronization;

public class Main {
    public static void main(String[] args) {

        //Demo synchronization issue

        System.out.println("Initial Counter: " + Counter.count);

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                Counter.incrementCounter();
            }
        });


        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                Counter.descCounter();
            }
        });


        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
            System.out.println("Final Counter: " + Counter.count);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
