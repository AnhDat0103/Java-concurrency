package highLevelConcurrencyObject.executors;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class FixedThreadPool {
    public static void main(String[] args) {
        Executor executor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 100; i++) {
            final int requestId = i;
                executor.execute(() -> {
                    RequestHandler handler = new RequestHandler("Request-" + requestId);
                    handler.run();
                });
        }
    }
}
