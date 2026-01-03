package highLevelConcurrencyObject.executors;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class CacheThreadPool {
    public static void main(String[] args) throws InterruptedException {
        Executor executor = Executors.newCachedThreadPool();

        for (int i = 0; i < 100; i++) {
            executor.execute(new RequestHandler("request-" + i));
            Thread.sleep(100);
        }
    }
}
