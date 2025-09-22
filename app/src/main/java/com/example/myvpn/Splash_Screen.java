package com.example.myvpn;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Splash_Screen extends AppCompatActivity {

    private static final int SPLASH_DURATION = 3000; // 3 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        initAnimations();
        navigateToMain();
    }

    private void initAnimations() {
        ImageView shieldIcon = findViewById(R.id.iv_vpn_shield);
        TextView appTitle = findViewById(R.id.tv_app_title);
        TextView appSubtitle = findViewById(R.id.tv_app_subtitle);

        // Fade in and scale animations
        Animation fadeInScale = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeInScale.setDuration(1000);

        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(800);
        fadeIn.setStartOffset(300);

        Animation fadeInSubtitle = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeInSubtitle.setDuration(600);
        fadeInSubtitle.setStartOffset(600);

        shieldIcon.startAnimation(fadeInScale);
        appTitle.startAnimation(fadeIn);
        appSubtitle.startAnimation(fadeInSubtitle);
    }

    private void navigateToMain() {
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(Splash_Screen.this, MainActivity.class);
            startActivity(intent);
            finish();

            // Add slide transition
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        }, SPLASH_DURATION);
    }
}