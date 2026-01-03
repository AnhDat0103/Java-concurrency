package highLevelConcurrencyObject.lockObject.service;

import highLevelConcurrencyObject.lockObject.entity.Cinema;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CinemaService {

    private final Cinema cinema;

    private final Lock lock = new ReentrantLock();

    public CinemaService(Cinema cinema){
        this.cinema = cinema;
    }

    public void bookSeat(){
        System.out.println(Thread.currentThread().getName() + " booking seat...");
        synchronized (cinema){
            if(cinema.getAvailableSeats() > 0){
                System.out.println(Thread.currentThread().getName() + " seat booked successfully");
                cinema.setAvailableSeats(cinema.getAvailableSeats() - 1);
            } else {
                System.out.println(Thread.currentThread().getName() + " failed to book seat, no seats available");
            }
        }
    }

    //best practice : sử dụng tryLock để tránh deadlock nếu có nhiều hơn 1 lock

    public void bookSeat2() {
        System.out.println(Thread.currentThread().getName() + " booking seat...");
        try{
            if(lock.tryLock(2, TimeUnit.SECONDS)){

                try{
                    Thread.sleep(3000);
                    if(cinema.getAvailableSeats() > 0){
                        System.out.println(Thread.currentThread().getName() + " seat booked successfully");
                        cinema.setAvailableSeats(cinema.getAvailableSeats() - 1);
                    } else {
                        System.out.println(Thread.currentThread().getName() + " failed to book seat, no seats available");
                    }
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " could not acquire lock, try again later");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
