package com.data.cloner.prankapp.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.data.cloner.prankapp.R;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.interstitial.InterstitialAd;

public class HelpActivity extends AppCompatActivity {
 ImageView imageView;
//    private InterstitialAd mInterstitialAd;
    int check = 0;
//    AdRequest adRequest;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);
        imageView=findViewById(R.id.imageView2);
//        adRequest = new AdRequest.Builder().build();
//        AdView mAdView;
//        mAdView = findViewById(R.id.adView);
//        mAdView.loadAd(adRequest);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HelpActivity.this,StartActivity.class);
                startActivity(intent);
            }
        });
    }
}