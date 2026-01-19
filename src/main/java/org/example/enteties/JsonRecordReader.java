package org.example.enteties;

import jakarta.json.bind.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class JsonRecordReader {
    public static ArrayList<Record> readRecords() {
        try {
            Jsonb jsonb = JsonbBuilder.create();
            String json = Files.readString(Paths.get("src/record.json"));

            return jsonb.fromJson(
                    json,
                    new ArrayList<Record>(){}.getClass().getGenericSuperclass()
            );

        } catch (Exception e) {
            return new ArrayList<>(); // return empty list if file missing
        }
    }
}
