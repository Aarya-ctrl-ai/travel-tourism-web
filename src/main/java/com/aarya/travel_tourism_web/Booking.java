
package com.aarya.travel_tourism_web;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String destination;

    private String packageName;

    private int persons;

    private LocalDate bookingDate;

    private String status;

    public Booking() {
    }

    public Booking(String username, String destination,
                   String packageName, int persons,
                   LocalDate bookingDate, String status) {
        this.username = username;
        this.destination = destination;
        this.packageName = packageName;
        this.persons = persons;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getDestination() {
        return destination;
    }

    public String getPackageName() {
        return packageName;
    }

    public int getPersons() {
        return persons;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public String getStatus() {
        return status;
    }
}
