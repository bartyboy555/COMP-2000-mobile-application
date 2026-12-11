package com.example.comp_2000_mobile_application.database;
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

    public static final String USERS = "USERS";
    public static final String COLUMN_ID = "ID";
    public static final String COLUMN_FNAME = "FNAME";
    public static final String COLUM_LNAME = "LNAME";
    public static final String COLUMN_EMAIL = "EMAIL";
    public static final String COLUMN_PASSWORD = "PASSWORD";
    public static final String COLUMN_MANAGER = "MANAGER";
    public static final String ROOMS_TABLE = "ROOMS";
    public static final String COLUMN_ROOM_ID = "room_id";
    public static final String COLUMN_ROOM_NAME = "room_name";
    public static final String COLUMN_ROOM_CAPACITY = "room_capacity";
    public static final String COLUMN_ROOM_TYPE = "room_type";

    public DataBaseHelper(@Nullable Context context) {
        super(context, "UsersAndRooms.db", null, 1);
    }

    // this method is called the first time the database is accessed
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTableStatement = "CREATE TABLE " + USERS + " (" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_FNAME + " VARCHAR, " + COLUM_LNAME + " VARCHAR, " + COLUMN_EMAIL + " VARCHAR, " + COLUMN_PASSWORD + " VARCHAR, " + COLUMN_MANAGER + " BOOL )";
    String createRoomsTableStatement = "CREATE TABLE " + ROOMS_TABLE + " (" + COLUMN_ROOM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_ROOM_NAME + " VARCHAR, " + COLUMN_ROOM_TYPE + " VARCHAR " + COLUMN_ROOM_CAPACITY + " INT)";

        db.execSQL(createUsersTableStatement);
    }

    // this method is called when the database changes or gets updated
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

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

                UserModel newUser = new UserModel(userID, fName, lName, email, password, isManager);
                returnList.add(newUser);

            } while (cursor.moveToNext());
        }
        else {
            /* do nothing if failure */
        }

        // close cursor and db when done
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
}
