package com.example.myvpn;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.VpnService;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.example.myvpn.Services.MyVpnService;

public class MainActivity extends AppCompatActivity {

    private enum ConnectionState {
        DISCONNECTED, CONNECTING, CONNECTED
    }

    private ConnectionState currentState = ConnectionState.DISCONNECTED;
    private static final int VPN_REQUEST_CODE = 1;
    private Button btnConnectionToggle;
    private TextView tvConnectionStatus;
    private TextView tvServerLocation;
    private ImageView ivConnectionShield;
    private View viewStatusRing;
    private CardView cardServerSelection;
    String Servername , ServerIcon , ServerIp , username , password;
    private int Serverport;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupClickListeners();
        LocalBroadcastManager.getInstance(this)
                .registerReceiver(vpnConnectedReceiver, new IntentFilter("ACTION_VPN_CONNECTED"));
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
        btnConnectionToggle.setOnClickListener(v -> {
            toggleConnection();

            // add more code here

            establishedVpnConnection();
        });

        cardServerSelection.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ServerSelectionActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btn_settings).setOnClickListener(v -> {
            // Open settings activity
        });
    }
    private void establishedVpnConnection() {
        Intent vpnintent = VpnService.prepare(MainActivity.this);
        if(vpnintent != null) {
            startActivityForResult(vpnintent, VPN_REQUEST_CODE);
        }
        else{
            startvpnwithip();
        }
    }

    private void startvpnwithip() {
        Intent vpnIntent = new Intent(MainActivity.this,VpnService.class);
        vpnIntent.putExtra("vpnip",ServerIp);
        vpnIntent.putExtra("vpnport",Serverport);
        startActivity(vpnIntent);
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
    private final BroadcastReceiver vpnConnectedReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            // now here handle the successfull vpn connection
            MyVpnService myvpnservice = MyVpnService.instance;
            if(myvpnservice != null && myvpnservice.getVpnInterface() != null){
                btnConnectionToggle.setText("Connected");
            }
            else{
                btnConnectionToggle.setText("Disconnected");
            }
        }
    };

}