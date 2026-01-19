package org.example.screen;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.enteties.Booking;
import org.example.enteties.JsonBookingReader;

import java.util.List;

public class BookingViewController {
    @FXML
    private TableView<Booking> bookingTableView;

    @FXML
    private TableColumn<Booking, String> userCol;
    @FXML
    private TableColumn<Booking, String> eventCol;
    @FXML
    private TableColumn<Booking, String> dateCol;
    @FXML
    private TableColumn<Booking, String> timeCol;
    @FXML
    private TableColumn<Booking, String> addressCol;

    private final BookingController controller = BookingController.getInstance();

    @FXML
    public void initialize() {
        userCol.setCellValueFactory(new PropertyValueFactory<>("user"));
        eventCol.setCellValueFactory(new PropertyValueFactory<>("eventType"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));

        bookingTableView.setItems((ObservableList<Booking>) JsonBookingReader.readBookings());
    }
}
