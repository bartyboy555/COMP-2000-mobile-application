package com.example.comp_2000_mobile_application.models;

public class BookingModel {

    int id;

    String bookingUsername;

    int bookingRoomId;

    String bookingDate, startTime, endTime, bookingStatus, roomName;

    // constructors


    public BookingModel(int id, int bookingRoomId, String bookingUsername, String bookingDate, String startTime, String endTime, String bookingStatus) {
        this.id = id;
        this.bookingRoomId = bookingRoomId;
        this.bookingUsername = bookingUsername;
        this.bookingDate = bookingDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.bookingStatus = bookingStatus;
    }

    public BookingModel(int id, int bookingRoomId, String bookingUsername, String bookingDate, String endTime, String startTime, String bookingStatus, String roomName) {
        this(id, bookingRoomId, bookingUsername, bookingDate, startTime, endTime, bookingStatus);
        this.roomName = roomName;
    }

    // to string


    @Override
    public String toString() {
        return "BookingModel{" +
                "id=" + id +
                ", bookingUsername='" + bookingUsername + '\'' +
                ", bookingRoomId=" + bookingRoomId +
                ", bookingDate='" + bookingDate + '\'' +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", bookingStatus='" + bookingStatus + '\'' +
                '}';
    }


    // getters and setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBookingUsername() {
        return bookingUsername;
    }

    public void setBookingUsername(String bookingUsername) {
        this.bookingUsername = bookingUsername;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getBookingRoomId() {
        return bookingRoomId;
    }

    public void setBookingRoomId(int bookingRoomId) {
        this.bookingRoomId = bookingRoomId;
    }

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

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }
}



