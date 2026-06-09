package com.example.teacher.database;

import android.provider.BaseColumns;

public class DatabaseContract {

    private DatabaseContract() {}

    public static class UserEntry implements BaseColumns {
        public static final String TABLE_NAME = "users";
        public static final String COLUMN_EMAIL = "email";
        public static final String COLUMN_PASSWORD = "password";
        public static final String COLUMN_NAME = "name";
        public static final String COLUMN_ROLE = "role"; // "guru" atau "siswa"
        public static final String COLUMN_CREATED_AT = "created_at";
    }

    public static class KelasEntry implements BaseColumns {
        public static final String TABLE_NAME = "kelas";
        public static final String COLUMN_NAMA_KELAS = "nama_kelas";
        public static final String COLUMN_DESKRIPSI = "deskripsi";
        public static final String COLUMN_GURU_ID = "guru_id";
        public static final String COLUMN_TANGGAL_DIBUAT = "tanggal_dibuat";
    }

    public static class MateriEntry implements BaseColumns {
        public static final String TABLE_NAME = "materi";
        public static final String COLUMN_JUDUL = "judul";
        public static final String COLUMN_DESKRIPSI = "deskripsi";
        public static final String COLUMN_KONTEN = "konten"; // link atau file path
        public static final String COLUMN_KELAS_ID = "kelas_id";
        public static final String COLUMN_GURU_ID = "guru_id";
        public static final String COLUMN_TANGGAL_DIBUAT = "tanggal_dibuat";
        public static final String COLUMN_TIPE = "tipe"; // "video", "pdf", "link"
        public static final String COLUMN_IS_NEW = "is_new"; // untuk notifikasi
    }
}