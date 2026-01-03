package processes_and_threads.sleep.practice_23_12;

public class SimpleThread {

    static void getMessage(String message ) {
        System.out.println(Thread.currentThread().getName() + ": " + message);
    }

    private static class MessageLoop implements  Runnable{

        private String[] messages = {
            "Hello everyone, i am Dat",
            "I am a Japanese Software Engineer in Techvify.",
            "I love coding and learning new technology.",
            "I hope to contribute to the development of the tech community."
        };

        @Override
        public void run() {
            for (String message : messages) {
                try {
                    Thread.sleep(4000);
                    getMessage(message);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Delay, in milliseconds before
        // we interrupt MessageLoop
        // thread (default one hour).
        long patience = 1000 * 60 * 60;

        // If command line argument
        // present, gives patience
        // in seconds.
        if (args.length > 0) {
            try {
                patience = Long.parseLong(args[0]) * 1000;
            } catch (NumberFormatException e) {
                System.err.println("Argument must be an integer.");
                System.exit(1);
            }
        }

        getMessage("Starting MessageLoop thread");
        long startTime = System.currentTimeMillis();
        Thread t = new Thread(new MessageLoop());
        t.start();

        getMessage("Waiting for MessageLoop thread to finish");
        // loop until MessageLoop
        // thread exits
        while (t.isAlive()) {
            getMessage("Still waiting...");
            // Wait maximum of 1 second
            // for MessageLoop thread
            // to finish.
            t.join(1000);
            if (((System.currentTimeMillis() - startTime) > patience)
                    && t.isAlive()) {
                getMessage("Tired of waiting!");
                t.interrupt();
                // Shouldn't be long now
                // -- wait indefinitely
                t.join();
            }
        }
        getMessage("Finally!");
    }
}

