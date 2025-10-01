package com.example.myvpn.Services;

import static android.webkit.ConsoleMessage.MessageLevel.LOG;

import android.content.Intent;
import android.net.VpnService;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.widget.Toast;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.example.myvpn.R;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;

public class MyVpnService extends VpnService {
    private static final String TAG = "my vpn service";
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private ParcelFileDescriptor VpnInterface;
    private String ServerIp;
    private int ServerPortNumber;
    private Handler handler = new Handler(Looper.getMainLooper());
    public  static final String ACTION_VPN_CONNECTED = "com.example.myvpn.Services";
    public static MyVpnService instance;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
    }

    public ParcelFileDescriptor getVpnInterface() {
        return VpnInterface;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if(intent != null){
            // get the server Ip address and port number from the intent but we will do that later
            ServerIp = intent.getStringExtra("vpnip");
            ServerPortNumber = intent.getIntExtra("vpnport",0);

            // now start the vpn service in a seperate thread
            Thread VpnThread = new Thread(new Runnable() {
                @Override
                public void run(){
                    MyVpnService.this.runVpnConnection();
                }
            });
        }
        return super.onStartCommand(intent, flags, startId);
    }

    private void runVpnConnection() {
        try {
            // Establish the vpn connection
            if(EstablishedVpnConnection()) {
                // call this method
                 readFromVpnInterface();
            }
        }
        catch (Exception e){
            Log.e(TAG, "error during Vpn connection" + e.getMessage());
        }
    }

    private boolean EstablishedVpnConnection() throws IOException {
        if(VpnInterface != null){
            Builder builder = new Builder();
            builder.addAddress(ServerIp, 32);//32 is the prefix length for single ip address
            builder.addRoute("0.0.0.0", 0);

            // now create the Vpn interface
            VpnInterface = builder.setSession(getString(R.string.app_name))
                    .setConfigureIntent(null).establish();
            return VpnInterface != null;

        }
        else{
            handler.post(new Runnable() {
                @Override
                public void run() {
                    onvpnconnectionsuccess();
                    Toast.makeText(MyVpnService.this, "Vpn connection already established", Toast.LENGTH_SHORT).show();
                }
            });
        }
        return true;
    }
    // now read from the vpn Interface and write to the network
    private void readFromVpnInterface() throws IOException {
        isRunning.set(true);
        ByteBuffer buffer = ByteBuffer.allocate(32767);
        while(isRunning.get()) {
            try{
                FileInputStream inputStream = new FileInputStream(VpnInterface.getFileDescriptor());
                int length = inputStream.read(buffer.array());
                if(length > 0){
                    String receivedData = new String(buffer.array(), 0, length);
                    //now send the recieved data to main activity using local broad cast reciever
                    Intent intent = new Intent("recieved_data_from_vpn");
                    intent.putExtra("data", receivedData);
                    LocalBroadcastManager.getInstance(this).sendBroadcast(intent);

                    // now create a method to write the processed data to the network
                    writetonetwork(buffer,length);

                }
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
    }

    private void writetonetwork(ByteBuffer buffer, int length) {
        String processedData = new String(buffer.array(), 0, length);
        try {
            Socket socket = new Socket(ServerIp, ServerPortNumber);
            OutputStream outputStream = socket.getOutputStream();

            // Convert the processed data to bytes and write to the server
            byte[] dataBytes = processedData.getBytes(StandardCharsets.UTF_8);
            outputStream.write(dataBytes);

            // Close resources
            outputStream.close();
            socket.close();

        } catch (IOException e) {
            Log.e(TAG,"error sending data to the server" + e.getMessage());
        }
    }

    @Override
    public void onDestroy() {
        // create method to stop vpn connection
        stopVpnConnection();
        super.onDestroy();

    }

    private void stopVpnConnection() {
        isRunning.set(false);
        if (VpnInterface != null){
            try{
                VpnInterface.close();
            }
            catch (Exception e){
                Log.e(TAG, "error closing the vpn interface" + e.getMessage());
            }
        }
    }

    private void onvpnconnectionsuccess(){
        // here we can send a message to the user through local broadcast for successfull connection
        Intent intent = new Intent(ACTION_VPN_CONNECTED);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

}
