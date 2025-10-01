package com.example.myvpn;

import android.net.Uri;

public class Utiles {
    //convert drawable Image source to string

    public static String getImageUrl(int ResourceId){
        return Uri.parse("android.resource://" + R.class.getPackage().getName() + "/" + ResourceId).toString();
    }

}
