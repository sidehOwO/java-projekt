package org.example.enteties;

import jakarta.json.bind.*;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class JsonItemWriter {
    public static void main(String[] args) {
        try {
            Jsonb jsonb = JsonbBuilder.create();

            List<Item> items = Arrays.asList(
                    new Item(1,"BIRTHDAY", new BigDecimal("200")),
                    new Item(2,"WEDDING", new BigDecimal("700")),
                    new Item(3,"FUNERAL", new BigDecimal("300")),
                    new Item(4,"CONCERT", new BigDecimal("500")),
                    new Item(5,"SPORT", new BigDecimal("100"))
            );

            String jsonLista = jsonb.toJson(items);
            Files.writeString(Paths.get("src/item.json"), jsonLista);
            System.out.println("\n✅ Podaci uspješno zapisani u JSON!");

        } catch (Exception e) {
            System.err.println("Pogreška: " + e.getMessage());
            e.printStackTrace();
        }
    }
}