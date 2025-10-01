package com.example.myvpn.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myvpn.Models.Server;
import com.example.myvpn.Models.ServerInfo;
import com.example.myvpn.R;
import com.example.myvpn.ServerSelectionActivity;

import java.util.ArrayList;

public class ServerListAdapter extends RecyclerView.Adapter<ServerListAdapter.MyViewHolder> {

    private Context context;
    private ArrayList<ServerInfo> ServerList;
    public ServerListAdapter(ArrayList<ServerInfo> ServerList, Context context) {
        this.context = context;
        this.ServerList = ServerList;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.serverlayout,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ServerInfo servers = ServerList.get(position);
        holder.countryname.setText(ServerList.get(position).getCountry());
        // for adding imageurl using glide library
        Glide.with(context).load(servers.getFlagUrl()).into(holder.serverIcon);

        holder.pingimageview.setImageResource(getSignalDrawable(servers.getPing()));
    }

    private int getSignalDrawable(int ping) {
        // customize the logic to map the ping value to a appropriate drawable file

        if(ping <= 10){
            return R.drawable.ic_signal_3;
        }else if(ping <= 20){
            return R.drawable.ic_signal_2;
        }else{
            return R.drawable.ic_signal_1;
        }
    }

    @Override
    public int getItemCount() {
        return ServerList.size();
    }
    public class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView serverIcon , pingimageview;
        TextView countryname , signalname;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            serverIcon = itemView.findViewById(R.id.serverIcon);
            signalname = itemView.findViewById(R.id.signalname);
            countryname = itemView.findViewById(R.id.countryname);
            pingimageview = itemView.findViewById(R.id.pingimageview);
        }
    }
}
