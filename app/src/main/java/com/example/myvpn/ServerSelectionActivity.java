package com.example.myvpn;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myvpn.Adapters.ServerListAdapter;
import com.example.myvpn.Models.Server;
import com.example.myvpn.Models.ServerInfo;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class ServerSelectionActivity extends AppCompatActivity {
    RecyclerView ServerRV;
    ServerListAdapter serverListAdapter;
    ImageView btn_back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_server_selection);
        ServerRV = findViewById(R.id.ServerRV);
        btn_back = findViewById(R.id.btn_back);
        ServerRV.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<ServerInfo> serverlist = parseJasonData();

        // set the adapter to array list
        serverListAdapter = new ServerListAdapter(serverlist, this);
        ServerRV.setAdapter(serverListAdapter);

        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ServerSelectionActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    private ArrayList<ServerInfo> parseJasonData() {
        ArrayList<ServerInfo> serverList = new ArrayList<>();
        try {
            //now read the jason data from assets folder
            InputStream inputstream = getAssets().open("server_list.json");
            int size = inputstream.available();
            byte[] buffer = new byte[size];
            inputstream.read(buffer);
            inputstream.close();
            String jasonData = new String(buffer, StandardCharsets.UTF_8);
            // now parse the data
            JSONArray jsonArray = new JSONArray(jasonData);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                String flagUrl = jsonObject.getString("flag");
                String country = jsonObject.getString("country");
                int ipport = jsonObject.getInt("port");
                String ipAddress = jsonObject.getString("ip");
                int ping = jsonObject.getInt("ping");
                // now add these data into model class
                ServerInfo serverInfo = new ServerInfo(ping, ipAddress, ipport, country, flagUrl);
                //add model class to list chutiye
                serverList.add(serverInfo);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return serverList;
    }
}