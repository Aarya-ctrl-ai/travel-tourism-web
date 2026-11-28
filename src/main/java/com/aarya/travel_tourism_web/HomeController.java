
package com.aarya.travel_tourism_web;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;

@Controller
public class HomeController {
    @Autowired
private BookingRepository bookingRepository;
    @Autowired
private UserRepository userRepository;

    @GetMapping("/")
    public String home() {
        return "signup";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        return "dashboard";
    }

    @GetMapping("/packages")
    public String packages(HttpSession session) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        return "packages";
    }
    @GetMapping("/hotels")
public String hotels(HttpSession session) {
    if (session.getAttribute("loggedInUser") == null) {
        return "redirect:/login";
    }
    return "hotels";
}
@GetMapping("/destinations")
public String destinations(HttpSession session) {
    if (session.getAttribute("loggedInUser") == null) {
        return "redirect:/login";
    }
    return "destinations";
}
@GetMapping("/bookings")
public String bookings(HttpSession session, Model model) {

    String username = (String) session.getAttribute("loggedInUser");

    if (username == null) {
        return "redirect:/login";
    }

    model.addAttribute("bookings",
            bookingRepository.findByUsername(username));

    return "bookings";
}
@GetMapping("/profile")
public String profile(HttpSession session, Model model) {

    String username = (String) session.getAttribute("loggedInUser");

    if (username == null) {
        return "redirect:/login";
    }

    User user = userRepository.findByUsername(username).orElse(null);

    if (user == null) {
        return "redirect:/login";
    }

    model.addAttribute("user", user);
    return "profile";
}
@GetMapping("/about")
public String about(HttpSession session) {
    if (session.getAttribute("loggedInUser") == null) {
        return "redirect:/login";
    }
    return "about";
}

}
