package com.tom.eyedra;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class splashActivity extends AppCompatActivity {
    private Handler handler = new Handler();

    private Runnable runnable;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
            runnable = new Runnable() {
                @Override
                public void run() {
                    Intent intent = new Intent(splashActivity.this, MainHome.class);
                    startActivity(intent);
                    finish();
                }
            };
            handler.postDelayed(runnable,3000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(runnable);
    }
}
