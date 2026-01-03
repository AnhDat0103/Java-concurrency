package highLevelConcurrencyObject.lockObject;

import highLevelConcurrencyObject.lockObject.entity.Cinema;
import highLevelConcurrencyObject.lockObject.service.CinemaService;

public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema("Grand Cinema", 10);

        CinemaService cinemaService = new CinemaService(cinema);

        Thread t1 = new Thread(cinemaService::bookSeat2);

        Thread t2 = new Thread(cinemaService::bookSeat2);

        t1.start();
        t2.start();

    }
}
