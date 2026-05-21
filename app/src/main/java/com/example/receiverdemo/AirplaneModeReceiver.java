package com.example.receiverdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class AirplaneModeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        // Vérifie si le broadcast reçu concerne le mode avion
        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {

            // Récupère l’état du mode avion
            boolean isAirplaneOn = intent.getBooleanExtra("state", false);

            // Message selon l’état
            String message = isAirplaneOn
                    ? "Mode Avion ACTIVÉ - Plus de connexion !"
                    : "Mode Avion DÉSACTIVÉ - Connexions rétablies";

            // Affiche le message
            Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        }
    }
}