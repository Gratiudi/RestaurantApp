package com.restaurant.system.restaurant_system.Reservations;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public void saveReservation(Reservation reservation) {
        if (reservation.getCustomerName() == null || reservation.getCustomerName().isBlank()
                || reservation.getPhoneNumber() == null || reservation.getPhoneNumber().isBlank()) {
            throw new IllegalArgumentException("Name and phone number are required.");
        }
        if (reservation.getReservationDate() == null || reservation.getReservationTime() == null) {
            throw new IllegalArgumentException("Choose a reservation date and time.");
        }
        if (reservation.getReservationDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Reservation date cannot be in the past.");
        }
        if (reservation.getGuests() < 1 || reservation.getGuests() > 20) {
            throw new IllegalArgumentException("Guest count must be between 1 and 20.");
        }
        reservationRepository.save(reservation);
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
}
