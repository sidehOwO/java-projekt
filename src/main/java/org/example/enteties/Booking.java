package org.example.enteties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Booking implements Serializable {
    public static final Logger logger = LoggerFactory.getLogger(Booking.class);

    public User user;
    public LocalDate date;
    public LocalTime time;
    public Item eventType;
    public Location location;
    public Bands bands;

    public Booking(){};
    public Booking(User user, LocalDate date, LocalTime time, Item eventType, Location location,  Bands bands) {
        this.user = user;
        this.date = date;
        this.time = time;
        this.eventType = eventType;
        this.location = location;
        this.bands = bands;

        logger.info("Nova rezervacija kreirana za korisnika: {}", user.getUsername());
        logger.debug("Detalji rezervacije -> Event: {}, Datum: {}, Vrijeme: {}",
                eventType.getEventType(), date, time);
    }

    public Item getEventType() {
        return eventType;
    }

    public String getBand() {
        return bands.toString();
    }
    public void info(){};

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Bands getBands() {
        return bands;
    }

    public void setBands(Bands bands) {
        this.bands = bands;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public void setEventType(Item eventType) {
        this.eventType = eventType;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

}
