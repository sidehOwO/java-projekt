package org.example.screen;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.StringConverter;
import org.example.enteties.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class AddBookingController {

    @FXML
    private ComboBox<User> userDropdown;
    @FXML
    private ComboBox<Item> eventDropdown;

    @FXML
    private ComboBox<String> cityDropdown;
    @FXML
    private TextField streetInput;
    @FXML
    private TextField houseInput;

    @FXML
    private ComboBox<Integer> dayDropdown;
    @FXML
    private ComboBox<Integer> monthDropdown;
    @FXML
    private ComboBox<Integer> yearDropdown;
    @FXML
    private ComboBox<Integer> hourDropdown;
    @FXML
    private ComboBox<Integer> minuteDropdown;

    @FXML
    private TableView<Booking> bookingTable;

    @FXML
    private TableColumn<Booking, String> userCol;
    @FXML
    private TableColumn<Booking, String> eventCol;
    @FXML
    private TableColumn<Booking, String> priceCol;
    @FXML
    private TableColumn<Booking, String> dateCol;
    @FXML
    private TableColumn<Booking, String> timeCol;
    @FXML
    private TableColumn<Booking, String> addressCol;

    private final BookingController controller = BookingController.getInstance();

    private final DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final DateTimeFormatter timeFormatter =
            DateTimeFormatter.ofPattern("HH:mm");

    @FXML
    public void initialize() {

        var users = JsonUserReader.readUsers();
        userDropdown.setItems(FXCollections.observableArrayList(users));

        userDropdown.setConverter(new StringConverter<>() {
            @Override
            public String toString(User user) {
                return user != null ? user.getUsername() : "";
            }

            @Override
            public User fromString(String s) {
                return null;
            }
        });

//        userDropdown.setItems(FXCollections.observableArrayList(
//                new User.UserBuilder(1, "Marko123", "BoZiCjEnAj6655")
//                        .email("marko.m@gmail.com").phone("0966465258").build(),
//                new User.UserBuilder(2, "SARAAAAA", "Fdiy*UHUg76F&(")
//                        .email("sara.marul@gmail.com").build(),
//                new User.UserBuilder(3, "devito?", "idenAmaX586")
//                        .email("devito.business@yahoo.com").build()
//        ));

        userDropdown.setConverter(new StringConverter<>() {
            @Override
            public String toString(User user) {
                return user != null ? user.getUsername() : "";
            }

            @Override
            public User fromString(String s) {
                return null;
            }
        });

        // EVENTS
        eventDropdown.setItems(FXCollections.observableArrayList(
                new Item(1, "BIRTHDAY", new BigDecimal("200")),
                new Item(2, "WEDDING", new BigDecimal("700")),
                new Item(3, "FUNERAL", new BigDecimal("300")),
                new Item(4, "CONCERT", new BigDecimal("500")),
                new Item(5, "SPORT", new BigDecimal("100"))
        ));

        eventDropdown.setConverter(new StringConverter<>() {
            @Override
            public String toString(Item item) {
                return item != null ? item.getEventType() : "";
            }

            @Override
            public Item fromString(String s) {
                return null;
            }
        });

        // LOCATION
        cityDropdown.setItems(FXCollections.observableArrayList(
                "Zagreb", "Split", "Osijek"
        ));

        // DATE
        for (int i = 1; i <= 31; i++) dayDropdown.getItems().add(i);
        for (int i = 1; i <= 12; i++) monthDropdown.getItems().add(i);

        int year = LocalDate.now().getYear();
        for (int i = year; i <= year + 5; i++) yearDropdown.getItems().add(i);

        // TIME
        for (int i = 0; i < 24; i++) hourDropdown.getItems().add(i);
        for (int i = 0; i < 60; i++) minuteDropdown.getItems().add(i);

        // TABLE
        bookingTable.setItems(controller.getBookings());

        userCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getUser().getUsername())
        );

        eventCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getEventType().getEventType())
        );

        priceCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getEventType().getPrice().toString())
        );

        dateCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getDate().format(dateFormatter))
        );

        timeCol.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getTime().format(timeFormatter))
        );

        addressCol.setCellValueFactory(d ->
                new SimpleStringProperty(
                        d.getValue().getLocation().adress() + ", " +
                                d.getValue().getLocation().city()
                )
        );
    }

    @FXML
    private void handleAddBooking() {

        if (userDropdown.getValue() == null ||
                eventDropdown.getValue() == null ||
                cityDropdown.getValue() == null ||
                streetInput.getText().isBlank() ||
                houseInput.getText().isBlank() ||
                dayDropdown.getValue() == null ||
                monthDropdown.getValue() == null ||
                yearDropdown.getValue() == null ||
                hourDropdown.getValue() == null ||
                minuteDropdown.getValue() == null) {

            new Alert(Alert.AlertType.WARNING,
                    "Please fill in all fields!").showAndWait();
            return;
        }

        Location location = new Location(
                cityDropdown.getValue(),
                streetInput.getText() + " " + houseInput.getText()
        );

        LocalDate date = LocalDate.of(
                yearDropdown.getValue(),
                monthDropdown.getValue(),
                dayDropdown.getValue()
        );

        LocalTime time = LocalTime.of(
                hourDropdown.getValue(),
                minuteDropdown.getValue()
        );

        Booking booking = new Booking(
                userDropdown.getValue(),
                date,
                time,
                eventDropdown.getValue(),
                location,
                null
        );

        controller.addBooking(booking);
    }


}
