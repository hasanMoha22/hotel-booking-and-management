package com.hasan.HasanHotel.service.interfac;

import com.hasan.HasanHotel.dto.Response;
import com.hasan.HasanHotel.entity.Booking;

public interface IBookingService {

    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);

    Response findBookingByConfirmationCode(String confirmationCode);

    Response getAllBookings();

    Response cancelBooking(Long bookingId);

}
