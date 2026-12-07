package com.example.comp_2000_mobile_application;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DataBaseHelper extends SQLiteOpenHelper {

    public static final String USERS = "USERS";
    public static final String COLUMN_ID = "ID";
    public static final String COLUMN_FNAME = "FNAME";
    public static final String COLUM_LNAME = "LNAME";
    public static final String COLUMN_EMAIL = "EMAIL";
    public static final String COLUMN_PASSWORD = "PASSWORD";
    public static final String COLUMN_MANAGER = "MANAGER";

    public DataBaseHelper(@Nullable Context context) {
        super(context, "UsersAndRooms.db", null, 1);
    }

    // this method is called the first time the database is accessed
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableStatement = "CREATE TABLE " + USERS + " (" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_FNAME + " VARCHAR, " + COLUM_LNAME + " VARCHAR, " + COLUMN_EMAIL + " VARCHAR, " + COLUMN_PASSWORD + " VARCHAR, " + COLUMN_MANAGER + " BOOL )";

        db.execSQL(createTableStatement);
    }

    // this method is called when the database changes or gets updated
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public boolean addOne(UserModel usermodel) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_FNAME, usermodel.firstName);
        cv.put(COLUM_LNAME, usermodel.lastName);
        cv.put(COLUMN_EMAIL, usermodel.email);
        cv.put(COLUMN_PASSWORD, usermodel.password);
        cv.put(COLUMN_MANAGER, usermodel.isManager);

        long insert = db.insert(USERS, null, cv);
        if (insert == -1) {
            return false;
        } else {
            return true;
        }


    }
}
