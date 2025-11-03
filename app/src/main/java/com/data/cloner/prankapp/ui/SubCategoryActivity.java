package com.data.cloner.prankapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.data.cloner.prankapp.Adapters.Adapter;
import com.data.cloner.prankapp.ItemClickListener;
import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.constants.Constant;
import com.data.cloner.prankapp.favorite.AppPreference;
import com.data.cloner.prankapp.favorite.PreferenceManagers;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.interstitial.InterstitialAd;

public class SubCategoryActivity extends AppCompatActivity {
   Adapter subCategoryAdapter;
   RecyclerView recyclerView;
    ItemClickListener itemClickListener;
    TextView sndPrankTxt;
    ImageView imageView2;
    private InterstitialAd mInterstitialAd;
    int check = 0 ;
    AdRequest adRequest;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_sub_category);
        adRequest = new AdRequest.Builder().build();
        AdView mAdView;
        mAdView = findViewById(R.id.adView);
        mAdView.loadAd(adRequest);
        recyclerView=findViewById(R.id.recyclerView);
        sndPrankTxt=findViewById(R.id.sndPrankTxt);
        imageView2=findViewById(R.id.imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SubCategoryActivity.this,MainActivity.class);
                startActivity(intent);
            }
        });
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("MyPref", 0);
            PreferenceManagers preferenceManager = new PreferenceManagers(sharedPreferences);
            AppPreference appPreferences = new AppPreference(preferenceManager);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(SubCategoryActivity.this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setHasFixedSize(true);
        Intent intent = getIntent();
       String pos = intent.getStringExtra("pos");

        itemClickListener=new ItemClickListener() {
            @Override
            public void onClick(int position, String value) {
                Intent intent = new Intent(SubCategoryActivity.this, DetailActivity.class);
                intent.putExtra("position",value);
               startActivity(intent);
//                Toast.makeText(view.getContext(), "position we got is :" + modelArrayList.get(position).getCategoryName(), Toast.LENGTH_SHORT).show();

                // Display toast

            }
        };

        Log.i("pos","position we got is :" +   intent.getStringExtra("pos"));
        switch (pos) {
            case "Fart Sound":
                subCategoryAdapter = new Adapter(Constant.fartList,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Fart sound");
                recyclerView.setAdapter(subCategoryAdapter);

                break;
            case "Hair Clipper":
                subCategoryAdapter = new Adapter(Constant.hairClipperList,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Hair Clipper");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Laughing And Clapping":
                subCategoryAdapter = new Adapter(Constant.laughingAndClapping,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Laughing and Clapping");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Airhorn":
                subCategoryAdapter = new Adapter(Constant.airHorn,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Airhorn");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Burp":
                subCategoryAdapter = new Adapter(Constant.Burp,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Burp");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Breaking":
                subCategoryAdapter = new Adapter(Constant.breaking,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Breaking");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Baby Sneeze":
                subCategoryAdapter = new Adapter(Constant.babySneeze,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Baby Sneeze");
                recyclerView.setAdapter(subCategoryAdapter);
                break;

            case "Door Bell":
                subCategoryAdapter = new Adapter(Constant.doorBell,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Door Bell");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Car":
                subCategoryAdapter = new Adapter(Constant.car,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Car");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Men Sneeze":
                subCategoryAdapter = new Adapter(Constant.menSneeze,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Men Sneeze");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Police":
                subCategoryAdapter = new Adapter(Constant.police,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Police");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Man Cough":
                subCategoryAdapter = new Adapter(Constant.manCough,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Man cough");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Scary":
                subCategoryAdapter = new Adapter(Constant.scary,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Scary");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Women Cough":
                subCategoryAdapter = new Adapter(Constant.womenCough,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Women Cough");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Toilet Flushing":
                subCategoryAdapter = new Adapter(Constant.toiletFlushing,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Toilet Flushing");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Hair Dryer":
                subCategoryAdapter = new Adapter(Constant.hairDryer,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Hair Dryer");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Scissors":
                subCategoryAdapter = new Adapter(Constant.scissors,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Scissors");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Business and Office":
                subCategoryAdapter = new Adapter(Constant.office,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Business & office");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Animal Sound":
                subCategoryAdapter = new Adapter(Constant.animalSound,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Animal sound");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Blowing Nose":
                subCategoryAdapter = new Adapter(Constant.blowingNose,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Blowing Nose");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Doors":
                subCategoryAdapter = new Adapter(Constant.doors,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Doors");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Tools":
                subCategoryAdapter = new Adapter(Constant.tools,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Tools");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Clocking":
                subCategoryAdapter = new Adapter(Constant.clocking,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Clocking");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Boom":
                subCategoryAdapter = new Adapter(Constant.boom,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Boom");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Snoring":
                subCategoryAdapter = new Adapter(Constant.snoring,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Snoring");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Gurgting":
                subCategoryAdapter = new Adapter(Constant.gurting,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Gurgting");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Fun Anime":
                subCategoryAdapter = new Adapter(Constant.funAnime,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Fun Anime");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Meme Sound":
                subCategoryAdapter = new Adapter(Constant.memeSound,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Meme sound");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Baby Sound Meme":
                subCategoryAdapter = new Adapter(Constant.babySoundMeme,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Baby sound meme");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Video effect":
                subCategoryAdapter = new Adapter(Constant.videoEffect,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Video Effect");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Church Bell":
                subCategoryAdapter = new Adapter(Constant.churchBell,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Church Bell");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Snowball":
                subCategoryAdapter = new Adapter(Constant.snowBall,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Snowball");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "FireWork":
                subCategoryAdapter = new Adapter(Constant.fireWork,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("FireWork");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Countdown":
                subCategoryAdapter = new Adapter(Constant.countDown,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Countdown");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Cuckoo Clock":
                subCategoryAdapter = new Adapter(Constant.cuckooClock,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Cuckoo Clock");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
            case "Halloween":
                subCategoryAdapter = new Adapter(Constant.halloween,this,appPreferences,itemClickListener);
                sndPrankTxt.setText("Halloween");
                recyclerView.setAdapter(subCategoryAdapter);
                break;
        }

    }
    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }


}