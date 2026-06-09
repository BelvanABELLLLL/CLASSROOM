package com.example.teacher.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.example.teacher.models.Materi;
import com.example.teacher.models.User;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ruangmurid.db";
    private static final int DATABASE_VERSION = 1;

    // SQL untuk membuat tabel
    private static final String SQL_CREATE_USERS =
            "CREATE TABLE " + DatabaseContract.UserEntry.TABLE_NAME + " (" +
                    DatabaseContract.UserEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    DatabaseContract.UserEntry.COLUMN_EMAIL + " TEXT UNIQUE NOT NULL," +
                    DatabaseContract.UserEntry.COLUMN_PASSWORD + " TEXT NOT NULL," +
                    DatabaseContract.UserEntry.COLUMN_NAME + " TEXT NOT NULL," +
                    DatabaseContract.UserEntry.COLUMN_ROLE + " TEXT NOT NULL," +
                    DatabaseContract.UserEntry.COLUMN_CREATED_AT + " TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ");";

    private static final String SQL_CREATE_KELAS =
            "CREATE TABLE " + DatabaseContract.KelasEntry.TABLE_NAME + " (" +
                    DatabaseContract.KelasEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    DatabaseContract.KelasEntry.COLUMN_NAMA_KELAS + " TEXT NOT NULL," +
                    DatabaseContract.KelasEntry.COLUMN_DESKRIPSI + " TEXT," +
                    DatabaseContract.KelasEntry.COLUMN_GURU_ID + " INTEGER NOT NULL," +
                    DatabaseContract.KelasEntry.COLUMN_TANGGAL_DIBUAT + " TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY (" + DatabaseContract.KelasEntry.COLUMN_GURU_ID + ") " +
                    "REFERENCES " + DatabaseContract.UserEntry.TABLE_NAME + "(" + DatabaseContract.UserEntry._ID + ")" +
                    ");";

    private static final String SQL_CREATE_MATERI =
            "CREATE TABLE " + DatabaseContract.MateriEntry.TABLE_NAME + " (" +
                    DatabaseContract.MateriEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    DatabaseContract.MateriEntry.COLUMN_JUDUL + " TEXT NOT NULL," +
                    DatabaseContract.MateriEntry.COLUMN_DESKRIPSI + " TEXT," +
                    DatabaseContract.MateriEntry.COLUMN_KONTEN + " TEXT NOT NULL," +
                    DatabaseContract.MateriEntry.COLUMN_KELAS_ID + " INTEGER NOT NULL," +
                    DatabaseContract.MateriEntry.COLUMN_GURU_ID + " INTEGER NOT NULL," +
                    DatabaseContract.MateriEntry.COLUMN_TANGGAL_DIBUAT + " TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    DatabaseContract.MateriEntry.COLUMN_TIPE + " TEXT NOT NULL," +
                    DatabaseContract.MateriEntry.COLUMN_IS_NEW + " INTEGER DEFAULT 1," +
                    "FOREIGN KEY (" + DatabaseContract.MateriEntry.COLUMN_KELAS_ID + ") " +
                    "REFERENCES " + DatabaseContract.KelasEntry.TABLE_NAME + "(" + DatabaseContract.KelasEntry._ID + ")," +
                    "FOREIGN KEY (" + DatabaseContract.MateriEntry.COLUMN_GURU_ID + ") " +
                    "REFERENCES " + DatabaseContract.UserEntry.TABLE_NAME + "(" + DatabaseContract.UserEntry._ID + ")" +
                    ");";

    private static final String SQL_DELETE_USERS =
            "DROP TABLE IF EXISTS " + DatabaseContract.UserEntry.TABLE_NAME;
    private static final String SQL_DELETE_KELAS =
            "DROP TABLE IF EXISTS " + DatabaseContract.KelasEntry.TABLE_NAME;
    private static final String SQL_DELETE_MATERI =
            "DROP TABLE IF EXISTS " + DatabaseContract.MateriEntry.TABLE_NAME;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_USERS);
        db.execSQL(SQL_CREATE_KELAS);
        db.execSQL(SQL_CREATE_MATERI);

        // Insert default guru account
        ContentValues guruValues = new ContentValues();
        guruValues.put(DatabaseContract.UserEntry.COLUMN_EMAIL, "guru@ruangmurid.com");
        guruValues.put(DatabaseContract.UserEntry.COLUMN_PASSWORD, "guru123");
        guruValues.put(DatabaseContract.UserEntry.COLUMN_NAME, "Guru Utama");
        guruValues.put(DatabaseContract.UserEntry.COLUMN_ROLE, "guru");
        db.insert(DatabaseContract.UserEntry.TABLE_NAME, null, guruValues);

        // Insert default kelas
        ContentValues kelasValues = new ContentValues();
        kelasValues.put(DatabaseContract.KelasEntry.COLUMN_NAMA_KELAS, "Kelas Utama");
        kelasValues.put(DatabaseContract.KelasEntry.COLUMN_DESKRIPSI, "Kelas untuk semua siswa");
        kelasValues.put(DatabaseContract.KelasEntry.COLUMN_GURU_ID, 1);
        db.insert(DatabaseContract.KelasEntry.TABLE_NAME, null, kelasValues);

        Log.d("DatabaseHelper", "Database created successfully");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(SQL_DELETE_MATERI);
        db.execSQL(SQL_DELETE_KELAS);
        db.execSQL(SQL_DELETE_USERS);
        onCreate(db);
    }

    @Override
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onUpgrade(db, oldVersion, newVersion);
    }

    // =============== USER METHODS ===============
    public boolean addUser(String email, String password, String name, String role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseContract.UserEntry.COLUMN_EMAIL, email);
        values.put(DatabaseContract.UserEntry.COLUMN_PASSWORD, password);
        values.put(DatabaseContract.UserEntry.COLUMN_NAME, name);
        values.put(DatabaseContract.UserEntry.COLUMN_ROLE, role);

        long result = db.insert(DatabaseContract.UserEntry.TABLE_NAME, null, values);
        return result != -1;
    }

    public User authenticateUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] projection = {
                DatabaseContract.UserEntry._ID,
                DatabaseContract.UserEntry.COLUMN_EMAIL,
                DatabaseContract.UserEntry.COLUMN_NAME,
                DatabaseContract.UserEntry.COLUMN_ROLE
        };

        String selection = DatabaseContract.UserEntry.COLUMN_EMAIL + " = ? AND " +
                DatabaseContract.UserEntry.COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {email, password};

        Cursor cursor = db.query(
                DatabaseContract.UserEntry.TABLE_NAME,
                projection,
                selection,
                selectionArgs,
                null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            User user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry._ID)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_EMAIL)));
            user.setName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_NAME)));
            user.setRole(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_ROLE)));
            cursor.close();
            return user;
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] projection = {DatabaseContract.UserEntry.COLUMN_EMAIL};
        String selection = DatabaseContract.UserEntry.COLUMN_EMAIL + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(
                DatabaseContract.UserEntry.TABLE_NAME,
                projection,
                selection,
                selectionArgs,
                null, null, null
        );

        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) {
            cursor.close();
        }
        return exists;
    }

    public User getUserById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] projection = {
                DatabaseContract.UserEntry._ID,
                DatabaseContract.UserEntry.COLUMN_EMAIL,
                DatabaseContract.UserEntry.COLUMN_NAME,
                DatabaseContract.UserEntry.COLUMN_ROLE
        };

        String selection = DatabaseContract.UserEntry._ID + " = ?";
        String[] selectionArgs = {String.valueOf(id)};

        Cursor cursor = db.query(
                DatabaseContract.UserEntry.TABLE_NAME,
                projection,
                selection,
                selectionArgs,
                null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            User user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry._ID)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_EMAIL)));
            user.setName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_NAME)));
            user.setRole(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_ROLE)));
            cursor.close();
            return user;
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    // =============== KELAS METHODS ===============
    public long addKelas(String namaKelas, String deskripsi, int guruId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseContract.KelasEntry.COLUMN_NAMA_KELAS, namaKelas);
        values.put(DatabaseContract.KelasEntry.COLUMN_DESKRIPSI, deskripsi);
        values.put(DatabaseContract.KelasEntry.COLUMN_GURU_ID, guruId);

        return db.insert(DatabaseContract.KelasEntry.TABLE_NAME, null, values);
    }

    public int getDefaultKelasId() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + DatabaseContract.KelasEntry._ID +
                " FROM " + DatabaseContract.KelasEntry.TABLE_NAME +
                " LIMIT 1";

        Cursor cursor = db.rawQuery(query, null);
        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            cursor.close();
            return id;
        }
        if (cursor != null) {
            cursor.close();
        }
        return 1; // Default to class ID 1
    }

    // =============== MATERI METHODS ===============
    public long addMateri(String judul, String deskripsi, String konten, String tipe, int guruId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseContract.MateriEntry.COLUMN_JUDUL, judul);
        values.put(DatabaseContract.MateriEntry.COLUMN_DESKRIPSI, deskripsi);
        values.put(DatabaseContract.MateriEntry.COLUMN_KONTEN, konten);
        values.put(DatabaseContract.MateriEntry.COLUMN_TIPE, tipe);
        values.put(DatabaseContract.MateriEntry.COLUMN_GURU_ID, guruId);
        values.put(DatabaseContract.MateriEntry.COLUMN_KELAS_ID, getDefaultKelasId());
        values.put(DatabaseContract.MateriEntry.COLUMN_IS_NEW, 1); // Mark as new

        return db.insert(DatabaseContract.MateriEntry.TABLE_NAME, null, values);
    }

    public List<Materi> getAllMateri() {
        List<Materi> materiList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + DatabaseContract.MateriEntry.TABLE_NAME +
                " ORDER BY " + DatabaseContract.MateriEntry.COLUMN_TANGGAL_DIBUAT + " DESC";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Materi materi = new Materi();
                materi.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry._ID)));
                materi.setJudul(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_JUDUL)));
                materi.setDeskripsi(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_DESKRIPSI)));
                materi.setKonten(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_KONTEN)));
                materi.setTipe(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_TIPE)));
                materi.setGuruId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_GURU_ID)));
                materi.setTanggalDibuat(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_TANGGAL_DIBUAT)));
                materi.setIsNew(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_IS_NEW)));
                materiList.add(materi);
            } while (cursor.moveToNext());
        }
        if (cursor != null) {
            cursor.close();
        }
        return materiList;
    }

    public Materi getMateriById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = DatabaseContract.MateriEntry._ID + " = ?";
        String[] selectionArgs = {String.valueOf(id)};

        Cursor cursor = db.query(
                DatabaseContract.MateriEntry.TABLE_NAME,
                null,
                selection,
                selectionArgs,
                null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            Materi materi = new Materi();
            materi.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry._ID)));
            materi.setJudul(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_JUDUL)));
            materi.setDeskripsi(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_DESKRIPSI)));
            materi.setKonten(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_KONTEN)));
            materi.setTipe(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_TIPE)));
            materi.setGuruId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_GURU_ID)));
            materi.setTanggalDibuat(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_TANGGAL_DIBUAT)));
            materi.setIsNew(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_IS_NEW)));
            cursor.close();
            return materi;
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    public int updateMateri(int id, String judul, String deskripsi, String konten, String tipe) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseContract.MateriEntry.COLUMN_JUDUL, judul);
        values.put(DatabaseContract.MateriEntry.COLUMN_DESKRIPSI, deskripsi);
        values.put(DatabaseContract.MateriEntry.COLUMN_KONTEN, konten);
        values.put(DatabaseContract.MateriEntry.COLUMN_TIPE, tipe);

        String selection = DatabaseContract.MateriEntry._ID + " = ?";
        String[] selectionArgs = {String.valueOf(id)};

        return db.update(DatabaseContract.MateriEntry.TABLE_NAME, values, selection, selectionArgs);
    }

    public int deleteMateri(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        String selection = DatabaseContract.MateriEntry._ID + " = ?";
        String[] selectionArgs = {String.valueOf(id)};
        return db.delete(DatabaseContract.MateriEntry.TABLE_NAME, selection, selectionArgs);
    }

    public int markAllMateriAsSeen() {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseContract.MateriEntry.COLUMN_IS_NEW, 0);

        return db.update(DatabaseContract.MateriEntry.TABLE_NAME, values, null, null);
    }

    public int getNewMateriCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT COUNT(*) FROM " + DatabaseContract.MateriEntry.TABLE_NAME +
                " WHERE " + DatabaseContract.MateriEntry.COLUMN_IS_NEW + " = 1";
        Cursor cursor = db.rawQuery(query, null);
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        if (cursor != null) {
            cursor.close();
        }
        return count;
    }

    public int getTotalMateriCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT COUNT(*) FROM " + DatabaseContract.MateriEntry.TABLE_NAME;
        Cursor cursor = db.rawQuery(query, null);
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        if (cursor != null) {
            cursor.close();
        }
        return count;
    }

    public List<Materi> getMateriByGuruId(int guruId) {
        List<Materi> materiList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selection = DatabaseContract.MateriEntry.COLUMN_GURU_ID + " = ?";
        String[] selectionArgs = {String.valueOf(guruId)};

        Cursor cursor = db.query(
                DatabaseContract.MateriEntry.TABLE_NAME,
                null,
                selection,
                selectionArgs,
                null, null,
                DatabaseContract.MateriEntry.COLUMN_TANGGAL_DIBUAT + " DESC"
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Materi materi = new Materi();
                materi.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry._ID)));
                materi.setJudul(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_JUDUL)));
                materi.setDeskripsi(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_DESKRIPSI)));
                materi.setKonten(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_KONTEN)));
                materi.setTipe(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_TIPE)));
                materi.setGuruId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_GURU_ID)));
                materi.setTanggalDibuat(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_TANGGAL_DIBUAT)));
                materi.setIsNew(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.MateriEntry.COLUMN_IS_NEW)));
                materiList.add(materi);
            } while (cursor.moveToNext());
        }
        if (cursor != null) {
            cursor.close();
        }
        return materiList;
    }

    public void closeDB() {
        SQLiteDatabase db = this.getReadableDatabase();
        if (db != null && db.isOpen()) {
            db.close();
        }
    }
}