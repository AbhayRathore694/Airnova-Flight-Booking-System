package com.project.Airnova.flight.booking.system.Service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import com.project.Airnova.flight.booking.system.Entity.Booking;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    public byte[] generateTicket(Booking booking) {

        try {

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            Document document = new Document();

            PdfWriter.getInstance(document, out);

            document.open();

            Font title = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD,
                    20
            );

            Paragraph heading =
                    new Paragraph("AIRNOVA E-TICKET", title);

            heading.setAlignment(Element.ALIGN_CENTER);

            document.add(heading);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Booking ID : " + booking.getId()));
            document.add(new Paragraph("Passenger : " + booking.getUser().getUsername()));
            document.add(new Paragraph("Flight No : " + booking.getFlight().getFlightNumber()));
            document.add(new Paragraph("Route : " +
                    booking.getFlight().getSource()
                    + " → "
                    + booking.getFlight().getDestination()));

            document.add(new Paragraph("Departure : " +
                    booking.getFlight().getDepartureTime()));

            document.add(new Paragraph("Arrival : " +
                    booking.getFlight().getArrivalTime()));

            document.add(new Paragraph("Seats Booked : " +
                    booking.getSeatCount()));

            document.add(new Paragraph("Status : " +
                    booking.getStatus()));

            document.add(new Paragraph(" "));
            document.add(new Paragraph(
                    "Thank you for choosing Airnova Airlines."
            ));

            document.close();

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}