package org.example.screen;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.example.enteties.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class PriceController {

    @FXML private Button minBtn;
    @FXML private Button maxBtn;
    @FXML private Label resultLabel;

    private final ObservableList<Booking> bookings = FXCollections.observableArrayList(
            new Booking(
                    new User.UserBuilder(1, "Marko123", "BoZiCjEnAj6655")
                            .email("marko.m@gmail.com").phone("0966465258").build(),
                    LocalDate.of(2025, 3, 15),
                    LocalTime.of(18, 30),
                    new Item(1, "BIRTHDAY", new BigDecimal("200")),
                    new Location("Zagreb", "Senoina ulica 1"),
                    null
            ),
            new Booking(
                    new User.UserBuilder(2, "SARAAAAA", "Fdiy*UHUg76F&(")
                            .email("sara.marul@gmail.com").build(),
                    LocalDate.of(2025, 6, 20),
                    LocalTime.of(14, 0),
                    new Item(2, "WEDDING", new BigDecimal("700")),
                    new Location("Split", "Ilica 2"),
                    null
            ),
            new Booking(
                    new User.UserBuilder(3, "devito?", "idenAmaX586")
                            .email("devito.business@yahoo.com").phone("0981234567").build(),
                    LocalDate.of(2024, 12, 5),
                    LocalTime.of(9, 45),
                    new Item(3, "FUNERAL", new BigDecimal("300")),
                    new Location("Osijek", "Mazuraniceva 3"),
                    null
            )
    );

    @FXML
    private void handleMinPrice() {
        BigDecimal min = bookings.stream()
                .map(b -> b.getEventType() != null ? b.getEventType().getPrice() : BigDecimal.ZERO)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        resultLabel.setText("Minimum price: " + min);
    }

    @FXML
    private void handleMaxPrice() {
        BigDecimal max = bookings.stream()
                .map(b -> b.getEventType() != null ? b.getEventType().getPrice() : BigDecimal.ZERO)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        resultLabel.setText("Maximum price: " + max);
    }
}
