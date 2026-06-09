package com.example.teacher.utils;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

public class NotificationHelper {
    public static void showNewMateriNotification(Context context, int count) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Materi Baru!");
        builder.setMessage("Ada " + count + " materi baru yang tersedia.");
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.setCancelable(false);
        builder.show();
    }
}