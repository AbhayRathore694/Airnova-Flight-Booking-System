package com.project.Airnova.flight.booking.system.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendBookingMail(
            String toEmail,
            String userName,
            String flightNumber,
            String source,
            String destination,
            String departureTime,
            String arrivalTime,
            int seatsBooked) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject("✈️ Airnova Flight Booking Confirmation");

        message.setText(
                "Dear " + userName + ",\n\n" +

                        "Your flight has been booked successfully.\n\n" +

                        "Flight Number: " + flightNumber + "\n" +
                        "Route: " + source + " → " + destination + "\n" +
                        "Departure: " + departureTime + "\n" +
                        "Arrival: " + arrivalTime + "\n" +
                        "Seats Booked: " + seatsBooked + "\n\n" +

                        "Thank you for choosing Airnova Airlines.\n\n" +

                        "Regards,\n" +
                        "Airnova Airlines Team"
        );

        mailSender.send(message);
    }
}