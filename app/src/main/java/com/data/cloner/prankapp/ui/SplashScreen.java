package com.data.cloner.prankapp.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.service.ForegroundService;
import com.data.cloner.prankapp.windowManager.Window1;
import com.data.cloner.prankapp.windowManager.Window2;
import com.data.cloner.prankapp.windowManager.Window3;
import com.data.cloner.prankapp.windowManager.Window4;
import com.data.cloner.prankapp.windowManager.Window5;
import com.data.cloner.prankapp.windowManager.Window6;
import com.data.cloner.prankapp.windowManager.WindowCakroach;
import com.data.cloner.prankapp.windowManager.WindowMagarmash;
import com.data.cloner.prankapp.windowManager.WindowSnake;
import com.data.cloner.prankapp.windowManager.WindowSpider;

public class SplashScreen extends AppCompatActivity {
    TextView textView;
    private final Context context = this;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable onNext = this::onNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_splash_screen);

        textView=findViewById(R.id.txt);
        String text = "<font color=#6BB0F6>F</font>"+"unny"+  " <font color=#FE6D72>P</font>"+"ranks";
        textView.setText(Html.fromHtml(text));
        Intent intent = new Intent(SplashScreen.this, ForegroundService.class);
        stopService(intent);


    }
    @Override
    protected void onResume() {
        super.onResume();
        handler.postDelayed(onNext, 3000);
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(onNext);
    }
    private void onNext() {
        Intent intent = new Intent(SplashScreen.this, StartActivity.class);
        startActivity(intent);
        finish();
    }
    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }
}
