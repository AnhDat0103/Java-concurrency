package highLevelConcurrencyObject.executors;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class SingleThreadExecutor {
    public static void main(String[] args) throws InterruptedException {
        Executor executor = Executors.newSingleThreadExecutor();


        for (int i = 0; i < 100; i++) {
            executor.execute(new RequestHandler("Request-" + i));
        }

    }
}
