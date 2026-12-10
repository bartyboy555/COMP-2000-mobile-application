package com.example.comp_2000_mobile_application.models;

public class RoomModel {

    int id;

    String roomName;

    String roomType;

    int roomCapacity;



    // constructors

    public RoomModel(int id, String roomName, String roomType, int roomCapacity) {
        this.id = id;
        this.roomName = roomName;
        this.roomType = roomType;
        this.roomCapacity = roomCapacity;
    }


    //to string

    @Override
    public String toString() {
        return "RoomModel{" +
                "id=" + id +
                ", roomName='" + roomName + '\'' +
                ", roomType='" + roomType + '\'' +
                ", roomCapacity=" + roomCapacity +
                '}';
    }


    // getters and setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getRoomCapacity() {
        return roomCapacity;
    }

    public void setRoomCapacity(int roomCapacity) {
        this.roomCapacity = roomCapacity;
    }
}










