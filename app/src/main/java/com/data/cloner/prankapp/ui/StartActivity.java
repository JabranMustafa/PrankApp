package com.data.cloner.prankapp.ui;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Toolbar;

import com.data.cloner.prankapp.BuildConfig;
import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.service.ForegroundService;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.material.navigation.NavigationView;

public class StartActivity extends AppCompatActivity {
    ConstraintLayout cardListBtn;
    ConstraintLayout cameraPrank, brokenScreen, animalPrank;
    TextView txtFunny;
    NavigationView nav;
    ActionBarDrawerToggle toggle;
    DrawerLayout drawerLayout;
    ImageView imageView;
    private InterstitialAd mInterstitialAd;
    int check = 0;
    AdRequest adRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_start);
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
        adRequest = new AdRequest.Builder().build();
        loadIntertisialAds();
        AdView mAdView;
        mAdView = findViewById(R.id.adView);
        mAdView.loadAd(adRequest);
        Intent intent = new Intent(StartActivity.this, ForegroundService.class);
        stopService(intent);
        txtFunny = findViewById(R.id.txtFunny);
        imageView = findViewById(R.id.menu);
        String text = "<font color=#6BB0F6>F</font>" + "unny" + " <font color=#FE6D72>P</font>" + "ranks";
        txtFunny.setText(Html.fromHtml(text));
        nav = (NavigationView) findViewById(R.id.navmenu);
        drawerLayout = (DrawerLayout) findViewById(R.id.drawer);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });
        nav.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                switch (menuItem.getItemId()) {
                    case R.id.help:
                        Intent intentFavorite = new Intent(StartActivity.this, HelpActivity.class);
                        startActivity(intentFavorite);
                        break;
                    case R.id.rateUS:
                        goToMyApp(true);
                        break;

                    case R.id.share:
                        try {
                            Intent shareIntent = new Intent(Intent.ACTION_SEND);
                            shareIntent.setType("text/plain");
                            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "My application name");
                            String shareMessage = "\nLet me recommend you this application\n\n";
                            shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID + "\n\n";
                            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                            startActivity(Intent.createChooser(shareIntent, "choose one"));
                        } catch (Exception e) {
                            //e.toString();
                        }
                        break;

                    case R.id.privacy_policy:
                        Uri uri = Uri.parse("https://jbrothers111.blogspot.com/2024/04/privacy-policy-jbrothers-built-this-app_66.html"); // missing 'http://' will cause crashed
                        Intent intent1 = new Intent(Intent.ACTION_VIEW, uri);
                        startActivity(intent1);
                        break;
                }

                return true;
            }
        });

        cardListBtn = findViewById(R.id.card_list_button);
        cameraPrank = findViewById(R.id.cameraPrank);
        brokenScreen = findViewById(R.id.brokenScreen);
        animalPrank = findViewById(R.id.animalPrank);
        animalPrank.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                check = 3;
//                if (mInterstitialAd != null) {
//                    mInterstitialAd.show(StartActivity.this);
//                } else {
                    Intent intent = new Intent(StartActivity.this, AnimalPrankActivity.class);
                    startActivity(intent);
//                }
            }
        });
        cardListBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check = 1;
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(StartActivity.this);
                } else {
                    Intent intent = new Intent(StartActivity.this, MainActivity.class);
                    startActivity(intent);
                }
            }
        });

        cameraPrank.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check = 4;
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(StartActivity.this);
                } else {
                    Intent intent = new Intent(StartActivity.this, ShowFavouriteItem.class);
                    startActivity(intent);
                }
            }
        });
        brokenScreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check = 2;
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(StartActivity.this);
                } else {
                    Intent intent = new Intent(StartActivity.this, BrokenScreenActivity.class);
                    startActivity(intent);
                }
            }
        });
    }

    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }

    @Override
    public void onBackPressed() {
        finishAffinity();
    }

    public void goToMyApp(boolean googlePlay) {//true if Google Play, false if Amazone Store
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse((googlePlay ? "market://details?id=" : "amzn://apps/android?p=") + getPackageName())));
        } catch (ActivityNotFoundException e1) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse((googlePlay ? "http://play.google.com/store/apps/details?id=" : "http://www.amazon.com/gp/mas/dl/android?p=") + getPackageName())));
            } catch (ActivityNotFoundException e2) {
                Toast.makeText(this, "You don't have any app that can open this link", Toast.LENGTH_SHORT).show();
            }

        }
    }

    private void loadIntertisialAds() {
        InterstitialAd.load(this, getString(R.string.intertisial), adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        // The mInterstitialAd reference will be null until
                        // an ad is loaded.
                        mInterstitialAd = interstitialAd;
                        mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                            @Override
                            public void onAdClicked() {
                                // Called when a click is recorded for an ad.
                                Log.d("TAG", "Ad was clicked.");
                            }

                            @Override
                            public void onAdDismissedFullScreenContent() {
                                // Called when ad is dismissed.
                                // Set the ad reference to null so you don't show the ad a second time.
                                Log.d("TAG", "Ad dismissed fullscreen content.");
                                mInterstitialAd = null;
                                loadIntertisialAds();
                                if (check == 1) {
                                    Intent sendStuff = new Intent(StartActivity.this, MainActivity.class);
                                    startActivity(sendStuff);
                                } else if (check == 2) {
                                    Intent sendStuff = new Intent(StartActivity.this, BrokenScreenActivity.class);
                                    startActivity(sendStuff);
                                } /*else if (check == 3) {
                                    Intent sendStuff = new Intent(StartActivity.this, AnimalPrankActivity.class);
                                    startActivity(sendStuff);
                                }*/ else if (check == 4) {
                                    Intent sendStuff = new Intent(StartActivity.this, ShowFavouriteItem.class);
                                    startActivity(sendStuff);
                                }


                            }

                            @Override
                            public void onAdFailedToShowFullScreenContent(AdError adError) {
                                // Called when ad fails to show.
                                Log.e("TAG", "Ad failed to show fullscreen content.");
                                mInterstitialAd = null;
                            }

                            @Override
                            public void onAdImpression() {
                                // Called when an impression is recorded for an ad.
                                Log.d("TAG", "Ad recorded an impression.");
                            }

                            @Override
                            public void onAdShowedFullScreenContent() {
                                // Called when ad is shown.
                                Log.d("", "Ad showed fullscreen content.");
                            }
                        });
                        Log.i("TAG", "onAdLoaded");
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        // Handle the error
                        Log.d("TAG", loadAdError.toString());
                        mInterstitialAd = null;
                    }
                });
    }

}