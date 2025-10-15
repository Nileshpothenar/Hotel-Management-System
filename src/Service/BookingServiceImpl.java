package Service;

import java.util.List;
import dao.BookingDAO;
import Model.Booking;

public class BookingServiceImpl implements IBookingService {

    private BookingDAO bookingDAO = new BookingDAO();

    @Override
    public boolean addBooking(Booking booking) {
        return bookingDAO.insertBooking(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingDAO.getBookings();
    }

    @Override
    public boolean deleteBooking(int bookingId) {
        return bookingDAO.deleteBooking(bookingId);
    }
}
