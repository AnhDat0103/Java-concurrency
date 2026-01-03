package synchronization;

public class DemoDeadLock {

    static class Friend {
        private final String name;

        public Friend(String name){
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public synchronized void brow(Friend friend){
            System.out.format("%s browing%n", friend.getName());
            friend.browBack(this);
        }

        public synchronized void browBack(Friend friend){
            System.out.format("%s browed back to %s%n", this.getName(), friend.getName());
        }
    }

    public static void main(String[] args) {
        final Friend f1 = new Friend("F1");
        final Friend f2 = new Friend("F2");

        Thread t1 = new Thread(() -> {
            f1.brow(f2);
        });

        Thread t2 = new Thread(() -> {
            f2.brow(f1);
        });

        t1.start();
        t2.start();

    }
}
