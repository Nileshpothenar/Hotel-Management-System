package Service;

import java.util.List;
import Model.Booking;

public interface IBookingService {
    boolean addBooking(Booking booking);
    List<Booking> getAllBookings();
    boolean deleteBooking(int bookingId);
}
