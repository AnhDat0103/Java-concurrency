package synchronization;

public class SyncCounter {

    public static int count = 0;

    public synchronized static void incrementCounter(){
        count ++;
    }

    public synchronized static void descCounter() {
        count --;
    }

    public synchronized static int getCount() {
        return count;
    }
}
