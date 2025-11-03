package com.data.cloner.prankapp.ui;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;

import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.service.ForegroundService;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class AnimalPrankActivity extends AppCompatActivity {
    ConstraintLayout snake, magarmash, cakroach, spider;
    ImageView imageView2;
    private InterstitialAd mInterstitialAd;
    int check = 0;
//    AdRequest adRequest;
    String pos,snake1,magarmash1,cakroach1,spider1,pos2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_animal_prank);
        snake1="1";
        magarmash1="2";
        cakroach1="3";
        spider1="4";
//       adRequest = new AdRequest.Builder().build();
//        loadIntertisialAds();
//        AdView mAdView;
//        mAdView = findViewById(R.id.adView);
//        mAdView.loadAd(adRequest);
        snake = findViewById(R.id.snake);
        magarmash = findViewById(R.id.magarmash);
        cakroach = findViewById(R.id.cakroach);
        imageView2 = findViewById(R.id.imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AnimalPrankActivity.this, StartActivity.class);
                startActivity(intent);
            }
        });
        spider = findViewById(R.id.spider);
        snake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                checkOverlayPermission();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    // check if the user has already granted
                    // the Draw over other apps permission
                    if (Settings.canDrawOverlays(AnimalPrankActivity.this)) {
                            // start the service based on the android version
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                                 intent.putExtra("snake1",snake1);
                                startForegroundService(intent);
                                finishAffinity();
//                    startForegroundService(new Intent(this, ChargingService.class));
                            } else {
                                Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                                intent.putExtra("snake1", snake1);
                                startService(intent);
                                finishAffinity();
//                            }
                        }
                    }
                }else {
                        Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                        intent.putExtra("snake1", snake1);
                        startService(intent);
                        finishAffinity();

                }
            }
        });
        magarmash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkOverlayPermission();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    // check if the user has already granted
                    // the Draw over other apps permission
                    if (Settings.canDrawOverlays(AnimalPrankActivity.this)) {
                        // start the service based on the android version
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                            intent.putExtra("magarmash1", magarmash1);
                            Log.i("values1","magarmash is :" +magarmash1);
                            startForegroundService(intent);
                            finishAffinity();
//                    startForegroundService(new Intent(this, ChargingService.class));
                        } else {
                            Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                            intent.putExtra("magarmash1", magarmash1);
                            Log.i("values1","magarmash is :" +magarmash1);

                            startService(intent);
                            finishAffinity();
//                            }
                        }
                    }
                }else {
                    Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                    intent.putExtra("magarmash1", magarmash1);
                    Log.i("values1","magarmash is :" +magarmash1);

                    startService(intent);
                    finishAffinity();

                }
//                check=3;
//                if (mInterstitialAd != null) {
//                    mInterstitialAd.show(AnimalPrankActivity.this);
//                }else {
//                    Intent intent = new Intent(AnimalPrankActivity.this, BrokenScreenDetail.class);
//                    intent.putExtra("magarmash", "magarmash");
//                    startActivity(intent);
//                }
            }
        });
        cakroach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkOverlayPermission();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    // check if the user has already granted
                    // the Draw over other apps permission
                    if (Settings.canDrawOverlays(AnimalPrankActivity.this)) {
                        // start the service based on the android version
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                            intent.putExtra("cakroach1", cakroach1);
                            startForegroundService(intent);
                            finishAffinity();
//                    startForegroundService(new Intent(this, ChargingService.class));
                        } else {
                            Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                            intent.putExtra("cakroach1", cakroach1);
                            startService(intent);
                            finishAffinity();
//                            }
                        }
                    }
                }else {
                    Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                    intent.putExtra("cakroach1", cakroach1);
                    startService(intent);
                    finishAffinity();

                }
//                check=2;
//                if (mInterstitialAd != null) {
//                    mInterstitialAd.show(AnimalPrankActivity.this);
//                }else {
//                    Intent intent = new Intent(AnimalPrankActivity.this, BrokenScreenDetail.class);
//                    intent.putExtra("cakroach", "cakroach");
//                    startActivity(intent);
//                }
            }
        });
        spider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkOverlayPermission();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    // check if the user has already granted
                    // the Draw over other apps permission
                    if (Settings.canDrawOverlays(AnimalPrankActivity.this)) {
                        // start the service based on the android version
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                            intent.putExtra("spider1", spider1);
                            startForegroundService(intent);
                            finishAffinity();
//                    startForegroundService(new Intent(this, ChargingService.class));
                        } else {
                            Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                            intent.putExtra("spider1", spider1);
                            startService(intent);
                            finishAffinity();
//                            }
                        }
                    }
                }else {
                    Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
                    intent.putExtra("spider1", spider1);
                    startService(intent);
                    finishAffinity();

                }
//                check=4;
//                if (mInterstitialAd != null) {
//                    mInterstitialAd.show(AnimalPrankActivity.this);
//                }else {
//                    Intent intent = new Intent(AnimalPrankActivity.this, BrokenScreenDetail.class);
//                    intent.putExtra("spider", "spider");
//                    startActivity(intent);
//                }
            }
        });
    }

    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(AnimalPrankActivity.this, StartActivity.class);
        startActivity(intent);
        finish();
    }
//    private void loadIntertisialAds() {
//        InterstitialAd.load(this,getString(R.string.intertisial), adRequest,
//                new InterstitialAdLoadCallback() {
//                    @Override
//                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
//                        // The mInterstitialAd reference will be null until
//                        // an ad is loaded.
//                        mInterstitialAd = interstitialAd;
//                        mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback(){
//                            @Override
//                            public void onAdClicked() {
//                                // Called when a click is recorded for an ad.
//                                Log.d("TAG", "Ad was clicked.");
//                            }
//
//                            @Override
//                            public void onAdDismissedFullScreenContent() {
//                                // Called when ad is dismissed.
//                                // Set the ad reference to null so you don't show the ad a second time.
//                                Log.d("TAG", "Ad dismissed fullscreen content.");
//                                mInterstitialAd = null;
//                                loadIntertisialAds();
//                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//                                    // check if the user has already granted
//                                    // the Draw over other apps permission
//                                    if (Settings.canDrawOverlays(AnimalPrankActivity.this)) {
//
//                                            // start the service based on the android version
//                                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//                                                Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
//                                                intent.putExtra("snake", snake1);
//                                                startForegroundService(intent);
//                                                finishAffinity();
////                    startForegroundService(new Intent(this, ChargingService.class));
//                                            } else {
//                                                Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
//                                                intent.putExtra("snake", snake1);
//                                                startService(intent);
//                                                finishAffinity();
//                                            }
//                                        }
//
//                                }else {
//
//                                        Intent intent = new Intent(AnimalPrankActivity.this, ForegroundService.class);
//                                        intent.putExtra("snake", snake1);
//                                        startService(intent);
//                                        finishAffinity();
//
//
//                                }
//                           if (check==2){
//                                    Intent intent = new Intent(AnimalPrankActivity.this, BrokenScreenDetail.class);
//                                    intent.putExtra("cakroach", "cakroach");
//                                    startActivity(intent);
//                                }else if (check==3){
//                                    Intent intent = new Intent(AnimalPrankActivity.this, BrokenScreenDetail.class);
//                                    intent.putExtra("magarmash", "magarmash");
//                                    startActivity(intent);
//                                }else if (check==4){
//                                    Intent intent = new Intent(AnimalPrankActivity.this, BrokenScreenDetail.class);
//                                    intent.putExtra("spider", "spider");
//                                    startActivity(intent);
//                                }
//
//                            }
//
//                            @Override
//                            public void onAdFailedToShowFullScreenContent(AdError adError) {
//                                // Called when ad fails to show.
//                                Log.e("TAG", "Ad failed to show fullscreen content.");
//                                mInterstitialAd = null;
//                            }
//
//                            @Override
//                            public void onAdImpression() {
//                                // Called when an impression is recorded for an ad.
//                                Log.d("TAG", "Ad recorded an impression.");
//                            }
//
//                            @Override
//                            public void onAdShowedFullScreenContent() {
//                                // Called when ad is shown.
//                                Log.d("", "Ad showed fullscreen content.");
//                            }
//                        });
//                        Log.i("TAG", "onAdLoaded");
//                    }
//
//                    @Override
//                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//                        // Handle the error
//                        Log.d("TAG", loadAdError.toString());
//                        mInterstitialAd = null;
//                    }
//                });
//    }
    public void checkOverlayPermission(){

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                new AlertDialog.Builder(this)
                        .setTitle("Overlay Permission Required")
                        .setMessage("This feature need overlay permission please allow the permission")

                        // Specifying a listener allows you to take an action before dismissing the dialog.
                        // The dialog is automatically dismissed when a dialog button is clicked.
                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                // Continue with delete operation
                                Intent myIntent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION);
                                startActivity(myIntent);
                            }
                        })

                        // A null listener allows the button to dismiss the dialog and take no further action.
//                        .setNegativeButton(android.R.string.no, null)
                        .setIcon(android.R.drawable.ic_menu_manage)
                        .show();
                // send user to the device settings

            }
        }
    }
}