package com.rahigatewaysapi.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rahigatewaysapi.dto.BookingRequestGuest;
import com.rahigatewaysapi.dto.BookingRequestUser;
import com.rahigatewaysapi.entity.Booking;
import com.rahigatewaysapi.entity.Customer;
import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.entity.Promotion;
import com.rahigatewaysapi.entity.Tour;
import com.rahigatewaysapi.entity.UserRegistration;
import com.rahigatewaysapi.repository.BookingRepository;
import com.rahigatewaysapi.repository.CustomerRepository;
import com.rahigatewaysapi.repository.PackageRepository;
import com.rahigatewaysapi.repository.PromotionRepository;
import com.rahigatewaysapi.repository.TourRepository;
import com.rahigatewaysapi.repository.UserRegistrationRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepo;
    private final CustomerRepository customerRepo;
    private final UserRegistrationRepository userRepo;
    private final TourRepository tourRepo;
    private final PackageRepository packageRepo;
    private final PromotionRepository promoRepo;

    @Autowired
    public BookingService(BookingRepository bookingRepo, CustomerRepository customerRepo,
						  UserRegistrationRepository userRepo, TourRepository tourRepo,
						  PackageRepository packageRepo, PromotionRepository promoRepo) {
		this.bookingRepo = bookingRepo;
		this.customerRepo = customerRepo;
		this.userRepo = userRepo;
		this.tourRepo = tourRepo;
		this.packageRepo = packageRepo;
		this.promoRepo = promoRepo;
	}
    // ⭐ GUEST BOOKING
    public Booking createGuestBooking(BookingRequestGuest req) {

        Customer customer = customerRepo.findByEmail(req.getEmail()).orElse(null);

        if (customer == null) {
            customer = new Customer();
            customer.setFirstName(req.getFirstName());
            customer.setLastName(req.getLastName());
            customer.setEmail(req.getEmail());
            customer.setPhone(req.getPhone());
            customer = customerRepo.save(customer);
        }

        Tour tour = tourRepo.findById(req.getTourID())
                .orElseThrow(() -> new RuntimeException("Tour not found"));

        PackageEntity pkg = req.getPackageID() != null
                ? packageRepo.findById(req.getPackageID()).orElse(null)
                : null;

        Promotion promo = req.getPromotionID() != null
                ? promoRepo.findById(req.getPromotionID()).orElse(null)
                : null;

        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setTour(tour);
        booking.setPackageEntity(pkg);
        booking.setPromotion(promo);
        booking.setBookingDate(LocalDate.now());
        booking.setNumberOfSeats(req.getNumberOfSeats());
        booking.setTotalAmount(req.getTotalAmount());

        return bookingRepo.save(booking);
    }


    // ⭐ REGISTERED USER BOOKING
    public Booking createUserBooking(String email, BookingRequestUser req) {

        // (1) Fetch UserRegistration
        UserRegistration user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // (2) Fetch or Create Customer
        Customer customer = customerRepo.findByEmail(email).orElse(null);

        if (customer == null) {
            customer = new Customer();
            customer.setFirstName(user.getFirstName());
            customer.setLastName(user.getLastName());
            customer.setEmail(user.getEmail());
        }

        // Always update phone from request
        customer.setPhone(req.getPhone());
        customer = customerRepo.save(customer);

        // (3) Tour & Packages
        Tour tour = tourRepo.findById(req.getTourID())
                .orElseThrow(() -> new RuntimeException("Tour not found"));

        PackageEntity pkg = req.getPackageID() != null
                ? packageRepo.findById(req.getPackageID()).orElse(null)
                : null;

        Promotion promo = req.getPromotionID() != null
                ? promoRepo.findById(req.getPromotionID()).orElse(null)
                : null;

        // (4) Create Booking
        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setTour(tour);
        booking.setPackageEntity(pkg);
        booking.setPromotion(promo);
        booking.setBookingDate(LocalDate.now());
        booking.setNumberOfSeats(req.getNumberOfSeats());
        booking.setTotalAmount(req.getTotalAmount());

        return bookingRepo.save(booking);
    }


    // ⭐ Guest Booking History
    public List<Booking> getGuestHistory(String email) {
        return bookingRepo.findByCustomerEmail(email);
    }

    // ⭐ Registered User Booking History
    public List<Booking> getUserHistory(Integer customerID) {
        return bookingRepo.findByCustomerCustomerID(customerID);
    }
}

