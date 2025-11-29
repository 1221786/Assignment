package com.example.trip;

import java.io.Serializable;

public class Trip implements Serializable {
    private String from, to, transport, tripType;
    private int day, month, year, hour, minute;
    private int imageResource;  // Store image as string for drawable resource name
    private boolean isPlane, isBus, isCar;

    // Constructor
    public Trip(String from, String to, int day, int month, int year, int hour, int minute, int imageResource,
                boolean isPlane, boolean isBus, boolean isCar, String transport, String tripType) {
        this.from = from;
        this.to = to;
        this.day = day;
        this.month = month;
        this.year = year;
        this.hour = hour;
        this.minute = minute;
        this.imageResource = imageResource;  // Use image name as a string
        this.isPlane = isPlane;
        this.isBus = isBus;
        this.isCar = isCar;
        this.transport = transport;
        this.tripType = tripType;
    }

    public Trip(String from, String to, int day, int month, int year, int hour, int minute, int imageResource , boolean isPlane, boolean isBus, boolean isCar, String business) {
        this.from = from;
        this.to = to;
        this.day = day;
        this.month = month;
        this.year = year;
        this.hour = hour;
        this.minute = minute;
        this.imageResource = imageResource;  // Use image name as a string
        this.isPlane = isPlane;
        this.isBus = isBus;
        this.isCar = isCar;
        this.transport = transport;
        this.tripType = tripType;
    }

    // Getters and Setters for trip details
    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }

    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public String getTransport() { return transport; }
    public void setTransport(String transport) { this.transport = transport; }

    public String getTripType() { return tripType; }
    public void setTripType(String tripType) { this.tripType = tripType; }



    public int getDay() { return day; }
    public void setDay(int day) { this.day = day; }

    public int getMonth() { return month; }
    public void setMonth(int month) { this.month = month; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getHour() { return hour; }
    public void setHour(int hour) { this.hour = hour; }

    public int getMinute() { return minute; }
    public void setMinute(int minute) { this.minute = minute; }

    public int getImageResource() { return imageResource; }
    public void setImageResource(int imageResource) { this.imageResource = imageResource; }

    // Getters and Setters for transportation checkboxes
    public boolean isPlane() { return isPlane; }
    public void setPlane(boolean isPlane) { this.isPlane = isPlane; }

    public boolean isBus() { return isBus; }
    public void setBus(boolean isBus) { this.isBus = isBus; }

    public boolean isCar() { return isCar; }
    public void setCar(boolean isCar) { this.isCar = isCar; }

    // Utility methods to return date and time in a formatted way
    public String getDate() { return day + "/" + month + "/" + year; }
    public String getTime() { return hour + ":" + minute; }
}
