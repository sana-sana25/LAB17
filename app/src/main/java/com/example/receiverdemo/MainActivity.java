package com.example.receiverdemo;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private AirplaneModeReceiver airplaneReceiver;
    private boolean isReceiverRegistered = false;

    private Button btnToggleAirplane;
    private Button btnSendCustom;

    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation du receiver
        airplaneReceiver = new AirplaneModeReceiver();

        // Liaison avec les composants XML
        tvStatus = findViewById(R.id.tvStatus);
        btnToggleAirplane = findViewById(R.id.btnToggleAirplane);
        btnSendCustom = findViewById(R.id.btnSendCustom);

        // Bouton activation/désactivation receiver mode avion
        btnToggleAirplane.setOnClickListener(v -> toggleAirplaneReceiver());

        // Bouton envoi broadcast personnalisé
        btnSendCustom.setOnClickListener(v -> sendCustomBroadcast());
    }

    // Active ou désactive le receiver dynamique
    private void toggleAirplaneReceiver() {

        if (!isReceiverRegistered) {

            // Filtre pour écouter le mode avion
            IntentFilter filter = new IntentFilter();
            filter.addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED);

            // Enregistrement du receiver
            registerReceiver(airplaneReceiver, filter);

            isReceiverRegistered = true;

            tvStatus.setText("Receiver Mode Avion : ACTIVÉ");
            btnToggleAirplane.setText("Désactiver Receiver Avion");

        } else {

            // Désactivation du receiver
            unregisterReceiver(airplaneReceiver);

            isReceiverRegistered = false;

            tvStatus.setText("Receiver Mode Avion : DÉSACTIVÉ");
            btnToggleAirplane.setText("Activer Receiver Avion");
        }
    }

    // Envoie un broadcast personnalisé
    private void sendCustomBroadcast() {

        Intent intent = new Intent("com.example.receiverdemo.CUSTOM_EVENT");

        intent.putExtra("message",
                "Bonjour depuis le custom broadcast !");

        intent.setPackage(getPackageName());
        sendBroadcast(intent);

        Toast.makeText(this,
                "Custom Broadcast envoyé !",
                Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {

        // Nettoyage du receiver
        if (isReceiverRegistered) {
            unregisterReceiver(airplaneReceiver);
        }

        super.onDestroy();
    }
}