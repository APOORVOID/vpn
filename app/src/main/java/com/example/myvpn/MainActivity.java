package com.example.myvpn;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private enum ConnectionState {
        DISCONNECTED, CONNECTING, CONNECTED
    }

    private ConnectionState currentState = ConnectionState.DISCONNECTED;
    private Button btnConnectionToggle;
    private TextView tvConnectionStatus;
    private TextView tvServerLocation;
    private ImageView ivConnectionShield;
    private View viewStatusRing;
    private CardView cardServerSelection;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupClickListeners();
        updateConnectionUI();
    }

    private void initViews() {
        btnConnectionToggle = findViewById(R.id.btn_connection_toggle);
        tvConnectionStatus = findViewById(R.id.tv_connection_status);
        tvServerLocation = findViewById(R.id.tv_server_location);
        ivConnectionShield = findViewById(R.id.iv_connection_shield);
        viewStatusRing = findViewById(R.id.view_status_ring);
        cardServerSelection = findViewById(R.id.card_server_selection);
    }

    private void setupClickListeners() {
        btnConnectionToggle.setOnClickListener(v -> toggleConnection());

        cardServerSelection.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ServerSelectionActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btn_settings).setOnClickListener(v -> {
            // Open settings activity
        });
    }

    private void toggleConnection() {
        if (currentState == ConnectionState.DISCONNECTED) {
            startConnection();
        } else if (currentState == ConnectionState.CONNECTED) {
            disconnectVPN();
        }
        // Do nothing if currently connecting
    }

    private void startConnection() {
        currentState = ConnectionState.CONNECTING;
        updateConnectionUI();

        // Simulate connection process
        handler.postDelayed(() -> {
            currentState = ConnectionState.CONNECTED;
            updateConnectionUI();
        }, 2000);
    }

    private void disconnectVPN() {
        currentState = ConnectionState.DISCONNECTED;
        updateConnectionUI();
    }

    private void updateConnectionUI() {
        switch (currentState) {
            case DISCONNECTED:
                tvConnectionStatus.setText("Disconnected");
                tvConnectionStatus.setTextColor(getResources().getColor(R.color.vpn_disconnected));
                btnConnectionToggle.setText("Connect");
                btnConnectionToggle.setBackground(getResources().getDrawable(R.drawable.button_disconnected));
                ivConnectionShield.setColorFilter(getResources().getColor(R.color.vpn_disconnected));
                viewStatusRing.setBackground(getResources().getDrawable(R.drawable.circle_border_disconnected));
                tvServerLocation.setVisibility(View.GONE);
                btnConnectionToggle.setEnabled(true);
                break;

            case CONNECTING:
                tvConnectionStatus.setText("Connecting...");
                tvConnectionStatus.setTextColor(getResources().getColor(R.color.vpn_connecting));
                btnConnectionToggle.setText("Connecting...");
                btnConnectionToggle.setBackground(getResources().getDrawable(R.drawable.button_connecting));
                ivConnectionShield.setColorFilter(getResources().getColor(R.color.vpn_connecting));
                viewStatusRing.setBackground(getResources().getDrawable(R.drawable.circle_border_connecting));
                tvServerLocation.setVisibility(View.GONE);
                btnConnectionToggle.setEnabled(false);
                break;

            case CONNECTED:
                tvConnectionStatus.setText("Connected");
                tvConnectionStatus.setTextColor(getResources().getColor(R.color.vpn_connected));
                btnConnectionToggle.setText("Disconnect");
                btnConnectionToggle.setBackground(getResources().getDrawable(R.drawable.button_connected));
                ivConnectionShield.setColorFilter(getResources().getColor(R.color.vpn_connected));
                viewStatusRing.setBackground(getResources().getDrawable(R.drawable.circle_border_connected));
                tvServerLocation.setVisibility(View.VISIBLE);
                tvServerLocation.setText("United States");
                btnConnectionToggle.setEnabled(true);
                break;
        }
    }
}