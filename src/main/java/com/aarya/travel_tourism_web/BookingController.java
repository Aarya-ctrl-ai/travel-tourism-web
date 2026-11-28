

package com.aarya.travel_tourism_web;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @GetMapping("/book")
    public String showBookingForm(
            @RequestParam(required = false) String destination,
            @RequestParam(required = false) String packageName,
            Model model,
            HttpSession session) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        model.addAttribute("selectedDestination", destination);
        model.addAttribute("selectedPackage", packageName);

        return "book";
    }

    @PostMapping("/create-booking")
    public String createBooking(
            @RequestParam String destination,
            @RequestParam String packageName,
            @RequestParam int persons,
            HttpSession session) {

        String username = (String) session.getAttribute("loggedInUser");

        if (username == null) {
            return "redirect:/login";
        }

        if (persons < 1 || persons > 10) {
            return "redirect:/book?error";
        }

        Booking booking = new Booking(
                username,
                destination,
                packageName,
                persons,
                LocalDate.now(),
                "Pending"
        );

        bookingRepository.save(booking);

       return "redirect:/booking-success";
    }
    @GetMapping("/booking-success")
public String bookingSuccess(HttpSession session) {

    if (session.getAttribute("loggedInUser") == null) {
        return "redirect:/login";
    }

    return "booking-success";
}
}
