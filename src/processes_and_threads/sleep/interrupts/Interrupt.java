package processes_and_threads.sleep.interrupts;

public class Interrupt {
    public static void main(String[] args) {


        //lưu ý ta có một kỹ thuật gắn cờ gọi là "interrupt flag"
        //khi một thread bị interrupt, cờ này sẽ được đặt thành true
        //và thread có thể kiểm tra cờ này để quyết định có nên dừng công việc hay không.
        // nói ngắn gọn, nó sẽ check xem thread có bị interrupt hay không

        Thread worker = new Thread(() -> {
            try{
                System.out.println("Tôi dự định ngủ 10s");
                Thread.sleep(10000);
                System.out.println("Tôi đã ngủ đủ 10s");
            } catch (InterruptedException e ) {
                System.out.println("Tôi bị đánh thức giữa trừng, không ngủ đủ 10s");
                return;
            }
        });


        worker.start();
        try{
            Thread.sleep(3000);
            worker.interrupt();
        } catch(InterruptedException e) {
            e.printStackTrace();};

    }
}
