package org.example.enteties;

import jakarta.json.bind.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class JsonBookingReader {

    public static ObservableList<Booking> readBookings() {
        try {
            Jsonb jsonb = JsonbBuilder.create();
            String json = Files.readString(Paths.get("src/booking.json"));

            return jsonb.fromJson(
                    json,
                    new ArrayList<Booking>(){}.getClass().getGenericSuperclass()
            );

        } catch (Exception e) {
            return FXCollections.observableArrayList(); // return empty list if file missing
        }
    }
}
