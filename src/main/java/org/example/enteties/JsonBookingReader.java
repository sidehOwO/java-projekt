package org.example.enteties;

import jakarta.json.bind.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class JsonBookingReader {

    public static List<Booking> readBookings() {
        try {
            System.out.println("Reading JSON from: " + Paths.get("data/booking.json").toAbsolutePath());

            Jsonb jsonb = JsonbBuilder.create();
            String json = Files.readString(Paths.get("data/booking.json"));

            return jsonb.fromJson(
                    json,
                    new ArrayList<User>(){}.getClass().getGenericSuperclass()
            );

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
