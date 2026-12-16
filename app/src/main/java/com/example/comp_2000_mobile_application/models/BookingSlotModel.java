package com.example.comp_2000_mobile_application.models;

public class BookingSlotModel {

    String startTime, endTime;
    boolean available;

    // constructors


    public BookingSlotModel(String startTime, String endTime, boolean available) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.available = available;
    }

    // to string


    @Override
    public String toString() {
        return "BookingSlotModel{" +
                "startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", available=" + available +
                '}';
    }

    // getters and setters


    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
