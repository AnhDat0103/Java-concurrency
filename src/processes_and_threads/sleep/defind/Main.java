package processes_and_threads.sleep.defind;

public class Main {
    public static void main(String[] args) {
        // Ta co 2 cach de khai bao mot thread trong java
        // Cach 1: Kế thừa từ lớp Thread
        // Cách 2 : Triển khai từ một interface Runnable
        // Cách 2 là cách phổ biến và linh hoạt hơn , vì trong java không hỗ trợ đa kế thừa,
        // Nếu ta kế thừa từ lớp Thread thì ta không thể kế thừa từ một lớp khác nữa.
        // Cả 2 cách đều yêu cầu ta phải override phương thức run() để định nghĩa công việc mà thread sẽ thực hiện.
        // Sau đó ta có thể tạo một đối tượng Thread và gọi phương thức start() để bắt đầu thực thi thread.

        // Voi mot thread implment từ Runnable
        // ta cần tạo một đối tượng Thread và truyền đối tượng Runnable vào constructor của Thread

        HelloRunnable helloRunnable = new HelloRunnable();
        Thread thread1 = new Thread(helloRunnable);
        thread1.start();


        // Voi mot thread ke thua tu lop Thread

        HelloThread helloThread = new HelloThread();
        helloThread.start();
    }
}
