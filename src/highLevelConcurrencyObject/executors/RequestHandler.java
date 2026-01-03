package highLevelConcurrencyObject.executors;

public class RequestHandler  implements Runnable{
    private final String name;

    public RequestHandler(String name) {
        this.name = name;
    }


    @Override
    public void run() {
        try{
            System.out.println(Thread.currentThread().getName() + " started processing " + name);
            Thread.sleep(500);
            System.out.println(Thread.currentThread().getName() + " finished processing " + name);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
