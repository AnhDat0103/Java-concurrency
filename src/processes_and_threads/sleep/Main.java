package processes_and_threads.sleep;

public class Main {
    public static void main(String[] args) {
        String[] messages = {
                "Hello everyone, i am Dat",
                "I am a Japanese Software Engineer in Techvify.",
                "I love coding and learning new technology.",
                "I hope to contribute to the development of the tech community."
        };

        try {

            for (int i = 0; i < messages.length; i++) {
                System.out.println(messages[i]);
                // Sleep 2 seconds
                Thread.sleep(2000);
            }
        } catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
