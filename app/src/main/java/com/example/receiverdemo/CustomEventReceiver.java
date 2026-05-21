package com.example.receiverdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class CustomEventReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        // Vérifie l'action du broadcast personnalisé
        if ("com.example.receiverdemo.CUSTOM_EVENT"
                .equals(intent.getAction())) {

            // Récupère le message envoyé
            String message = intent.getStringExtra("message");

            // Affiche le message
            Toast.makeText(
                    context,
                    "Custom reçu : " + message,
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}