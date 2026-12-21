package com.example.comp_2000_mobile_application.database;
import com.example.comp_2000_mobile_application.models.BookingModel;
import com.example.comp_2000_mobile_application.models.BookingSlotModel;
import com.example.comp_2000_mobile_application.models.RoomModel;
import com.example.comp_2000_mobile_application.models.UserModel;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.comp_2000_mobile_application.models.UserModel;

import java.util.ArrayList;
import java.util.List;

public class DataBaseHelper extends SQLiteOpenHelper {

    public static final String ROOMS_TABLE = "ROOMS";
    public static final String COLUMN_ROOM_ID = "room_id";
    public static final String COLUMN_ROOM_NAME = "room_name";
    public static final String COLUMN_ROOM_CAPACITY = "room_capacity";
    public static final String COLUMN_ROOM_TYPE = "room_type";
    public static final String BOOKINGS_TABLE = "BOOKINGS";
    public static final String COLUMN_BOOKING_ID = "booking_id";
    public static final String COLUMN_USERNAME = "username";
    public static final String COLUMN_BOOKING_DATE = "booking_date";
    public static final String COLUMN_START_TIME = "start_time";
    public static final String COLUMN_END_TIME = "end_time";
    public static final String COLUMN_BOOKING_STATUS = "booking_status";

    public DataBaseHelper(@Nullable Context context) {
        super(context, "BookingsAndRooms.db", null, 1);
    }

    // this method is called the first time the database is accessed
    @Override
    public void onCreate(SQLiteDatabase db) {
        // create table statements

        String createRoomsTableStatement =
                "CREATE TABLE " + ROOMS_TABLE +
                        " (" + COLUMN_ROOM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_ROOM_NAME + " TEXT, " +
                        COLUMN_ROOM_TYPE + " TEXT, " +
                        COLUMN_ROOM_CAPACITY + " INT )";

        String createBookingsTable =
                "CREATE TABLE " + BOOKINGS_TABLE +
                        " (" + COLUMN_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_USERNAME + " TEXT NOT NULL, " +
                        COLUMN_ROOM_ID + " INTEGER NOT NULL, " +
                        COLUMN_BOOKING_DATE + " TEXT NOT NULL, " +
                        COLUMN_START_TIME + " TEXT NOT NULL, " +
                        COLUMN_END_TIME + " TEXT NOT NULL, " +
                        COLUMN_BOOKING_STATUS + " TEXT DEFAULT 'PENDING')";


        // create rooms statements
        String createRoomsStatement = "INSERT INTO " + ROOMS_TABLE + " (" + COLUMN_ROOM_NAME + ", " + COLUMN_ROOM_CAPACITY + ", " + COLUMN_ROOM_TYPE + ") VALUES " +
                "('Meeting Room 1', 6, 'Meetings')," +
                "('Meeting Room 2', 8, 'Meetings')," +
                "('Meeting Room 3', 12, 'Meetings')," +
                "('Meeting Room 4', 11, 'Meetings')," +
                "('Meeting Room 5', 4, 'Meetings')," +
                "('Seminar Room 1', 20, 'Seminar')," +
                "('Seminar Room 2', 30, 'Seminar')";




        // executing SQL statements

        db.execSQL(createRoomsTableStatement);
        db.execSQL(createRoomsStatement);
        db.execSQL(createBookingsTable);

    }

    // this method is called when the database changes or gets updated
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }




    public ArrayList<RoomModel> getAllRooms() {

        ArrayList<RoomModel> rooms = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + ROOMS_TABLE + ";", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow("room_id"));

                String name = cursor.getString(cursor.getColumnIndexOrThrow("room_name"));

                String type = cursor.getString(cursor.getColumnIndexOrThrow("room_type"));

                int capacity = cursor.getInt(cursor.getColumnIndexOrThrow("room_capacity"));



                rooms.add(new RoomModel(id, name, type, capacity));
            }
            while (cursor.moveToNext());
        }

        cursor.close();

        return rooms;

    };

    public ArrayList<BookingModel> getRoomBookings(int roomId, String date) {

        // get room bookings of specific room and date

        ArrayList <BookingModel> bookings = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + BOOKINGS_TABLE +
                        " WHERE " + COLUMN_ROOM_ID + " = ?" +
                        " AND " + COLUMN_BOOKING_DATE + " = ? " +
                        " AND " + COLUMN_BOOKING_STATUS + " != ?",
                        new String[]{
                                String.valueOf(roomId),
                                date,
                                "CANCELLED"
                        }
                        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_ID));
                int bookingRoomId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_ID));
                String username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                String bookingDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_DATE));
                String startTime = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_START_TIME));
                String endTime = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_END_TIME));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_STATUS));

                BookingModel booking = new BookingModel(id, bookingRoomId, username, bookingDate, startTime, endTime, status);

                bookings.add(booking);

            } while (cursor.moveToNext());
        }

        cursor.close();
        return bookings;

    }



    public ArrayList<BookingModel> getPendingBookings(String date) {

        // get all pending room bookings on specific date for specific room

        ArrayList <BookingModel> bookings = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT b.*, r.room_name " +
                        "FROM " + BOOKINGS_TABLE + " b " +
                        "INNER JOIN " + ROOMS_TABLE + " r " +
                        "ON b.room_id = r.room_id " +
                        "WHERE b." + COLUMN_BOOKING_DATE + " = ? " +
                        "AND b." + COLUMN_BOOKING_STATUS + " = ?",

                new String[]{
                        date,
                        "PENDING"
                }
        );
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_ID));
                int bookingRoomId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_ID));
                String username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                String bookingDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_DATE));
                String startTime = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_START_TIME));
                String endTime = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_END_TIME));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_STATUS));
                String roomName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NAME));

                BookingModel booking = new BookingModel(id, bookingRoomId, username, bookingDate, startTime, endTime, status, roomName);

                bookings.add(booking);

            } while (cursor.moveToNext());
        }

        cursor.close();
        return bookings;

    }

    public ArrayList<BookingModel> getUsersBookings(String userName) {

        // get all users room bookings

        ArrayList <BookingModel> bookings = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT b.*, r.room_name " +
                        "FROM " + BOOKINGS_TABLE + " b " +
                        "INNER JOIN " + ROOMS_TABLE + " r " +
                        "ON b.room_id = r.room_id " +
                        "WHERE b." + COLUMN_USERNAME + " = ? ",

                new String[]{
                        userName
                }
        );
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_ID));
                int bookingRoomId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_ID));
                String username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                String bookingDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_DATE));
                String startTime = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_START_TIME));
                String endTime = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_END_TIME));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_STATUS));
                String roomName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NAME));

                BookingModel booking = new BookingModel(id, bookingRoomId, username, bookingDate, startTime, endTime, status, roomName);

                bookings.add(booking);

            } while (cursor.moveToNext());
        }

        cursor.close();
        return bookings;

    }



    public boolean addBooking(BookingModel bookingModel) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_USERNAME, bookingModel.getBookingUsername());
        cv.put(COLUMN_ROOM_ID, bookingModel.getBookingRoomId());
        cv.put(COLUMN_BOOKING_DATE, bookingModel.getBookingDate());
        cv.put(COLUMN_START_TIME, bookingModel.getStartTime());
        cv.put(COLUMN_END_TIME, bookingModel.getEndTime());
        cv.put(COLUMN_BOOKING_STATUS, bookingModel.getBookingStatus());

        long insert = db.insert(BOOKINGS_TABLE, null, cv);
        if (insert == -1) {
            return false;
        } else {

            return true;
        }
    }

    public boolean confirmBooking(int bookingId) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put(COLUMN_BOOKING_STATUS, "CONFIRMED");

        int rowsUpdated = db.update(
                BOOKINGS_TABLE,
                cv,
                COLUMN_BOOKING_ID + " = ?",
                new String[] {String.valueOf(bookingId)}
        );
        return rowsUpdated > 0;
    }

    public boolean cancelBooking(int bookingId) {
        SQLiteDatabase db = this.getWritableDatabase();

    ContentValues cv = new ContentValues();
    cv.put(COLUMN_BOOKING_STATUS, "CANCELLED");

    int rowsUpdated = db.update(
            BOOKINGS_TABLE,
            cv,
            COLUMN_BOOKING_ID + " = ?",
            new String[] {String.valueOf(bookingId)}
    );
        return rowsUpdated > 0;
    }



    // redundant User SQL functions
     /*
    public boolean addOne(UserModel usermodel) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_FNAME, usermodel.getFirstName());
        cv.put(COLUM_LNAME, usermodel.getLastName());
        cv.put(COLUMN_EMAIL, usermodel.getEmail());
        cv.put(COLUMN_PASSWORD, usermodel.getPassword());
        cv.put(COLUMN_MANAGER, usermodel.isManager());

        long insert = db.insert(USERS, null, cv);
        if (insert == -1) {
            return false;
        } else {
            return true;
        }

    }

    public List <UserModel> getAllUsers() {

        List<UserModel> returnList = new ArrayList<>();

        // get data from database

        String queryString = "SELECT * FROM " + USERS;

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(queryString, null);

        if (cursor.moveToFirst()) {
            // loop through the cursor (result set), create new user objects and put them into return list

            do {
                int userID = cursor.getInt(0);
                String fName = cursor.getString(1);
                String lName = cursor.getString (2);
                String email = cursor.getString(3);
                String password = cursor.getString(4);
                boolean isManager = cursor.getInt(5) == 1 ? true: false;

                //UserModel newUser = new UserModel(userID, fName, lName, email, password, isManager);
                //returnList.add(newUser);

            } while (cursor.moveToNext());
        }
        else {

        }

        close cursor and db when done
        cursor.close();
        db.close();
        return returnList;
    }


    public boolean checkDuplicateEmail(String COLUMN_EMAIL) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + USERS + " WHERE email = ?", new String[]{COLUMN_EMAIL});
        if (cursor.getCount() > 0)
            return true;
        else return false;


    }

    public boolean checkLoginDetails(String COLUMN_EMAIL, String COLUMN_PASSWORD) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + USERS + " WHERE email = ? AND password = ?", new String[]{COLUMN_EMAIL, COLUMN_PASSWORD});
        if (cursor.getCount() > 0)
            return true;
        else return false;
    }

    public boolean checkIfManager(String COLUMN_EMAIL, String COLUMN_MANAGER) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + USERS + " WHERE email = ? AND MANAGER = ?", new String[]{COLUMN_EMAIL, COLUMN_MANAGER});
        if (cursor.getCount() > 0)
            return true;
        else return false;
    }

      */
}

