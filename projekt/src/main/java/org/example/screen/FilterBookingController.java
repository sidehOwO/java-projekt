package org.example.screen;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.enteties.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class FilterBookingController {

    @FXML private ComboBox<String> filterDropdown;
    @FXML private TextField filterInput;

    @FXML private TableView<Booking> bookingTable;
    @FXML private TableColumn<Booking, String> userCol;
    @FXML private TableColumn<Booking, String> eventCol;
    @FXML private TableColumn<Booking, String> dateCol;
    @FXML private TableColumn<Booking, String> priceCol;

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
    public void initialize() {

        filterDropdown.setItems(FXCollections.observableArrayList(
                "Username", "Event", "Date"
        ));
        filterDropdown.setPromptText("Filter Type");

        filterInput.setPromptText("Enter value");

        bookingTable.setItems(bookings);

        userCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getUser().getUsername())
        );

        eventCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getEventType().toString())
        );

        dateCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getDate().toString())
        );

        priceCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getEventType().getPrice().toString())
        );
    }

    @FXML
    private void handleFilter() {

        String filter = filterDropdown.getValue();
        String value = filterInput.getText();

        ObservableList<Booking> filtered = bookings.filtered(b -> {
            if (filter == null || value == null || value.isBlank()) return true;

            return switch (filter) {
                case "Username" ->
                        b.getUser().getUsername().equalsIgnoreCase(value);
                case "Event" ->
                        b.getEventType().toString().equalsIgnoreCase(value);
                case "Date" ->
                        b.getDate().toString().equals(value);
                default -> true;
            };
        });

        bookingTable.setItems(filtered);
    }
}
