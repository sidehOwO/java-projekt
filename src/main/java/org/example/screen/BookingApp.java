package org.example.screen;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class BookingApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        MenuBar menuBar = new MenuBar();
        Menu info = new Menu("Info");
        Menu add = new Menu("Add");

        MenuItem BookingWindow = new MenuItem("Booking");
        MenuItem filterBookingWindow = new MenuItem("Filter Bookings");
        MenuItem priceWindow = new MenuItem("Min/Max Price");

        MenuItem UserAddWindow = new MenuItem("Add User");
        MenuItem EventAddWindow = new MenuItem("Add Event");
        MenuItem BookingAddWindow = new MenuItem("Add Booking");


        info.getItems().addAll(
                BookingWindow,
                filterBookingWindow,
                priceWindow
        );
        menuBar.getMenus().add(info);
        root.setTop(menuBar);

        add.getItems().addAll(
                UserAddWindow,
                EventAddWindow,
                BookingAddWindow);
        menuBar.getMenus().add(add);
        root.setTop(menuBar);


        root.setCenter(loadFXML("Booking.fxml"));

        BookingWindow.setOnAction(e ->
                root.setCenter(loadFXML("Booking.fxml"))
        );

        filterBookingWindow.setOnAction(e ->
                root.setCenter(loadFXML("FilterBookings.fxml"))
        );

        priceWindow.setOnAction(e ->
                root.setCenter(loadFXML("Price.fxml"))
        );

        Scene scene = new Scene(root, 1024, 720);
        primaryStage.setTitle("Booking Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Parent loadFXML(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/example/" + fxmlFile)
            );
            return loader.load();
        } catch (Exception e) {
            e.printStackTrace();
            return new Label("Failed to load: " + fxmlFile);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
