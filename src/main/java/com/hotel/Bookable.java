package com.hotel;

import java.time.LocalDate;

public interface Bookable {
    boolean isAvailable(LocalDate checkIn, LocalDate checkOut);
}
