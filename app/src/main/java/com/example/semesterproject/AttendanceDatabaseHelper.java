package com.example.semesterproject;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;


public class AttendanceDatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "AttendanceDB.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "attendance";

    public AttendanceDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "section TEXT, " +
                "student_name TEXT, " +
                "date TEXT, " +
                "status TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }


    public void insertAttendance(String section, String student, String date, String status) {

        SQLiteDatabase db = this.getWritableDatabase();

        String query = "INSERT INTO " + TABLE_NAME +
                " (section, student_name, date, status) VALUES ('" +
                section + "','" + student + "','" + date + "','" + status + "')";

        db.execSQL(query);


        Log.d("DB_CHECK", "Inserted: " + student + " | " + status);
    }

}
