package com.data.cloner.prankapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.data.cloner.prankapp.R;

public class DetailActivity extends AppCompatActivity {
    MediaPlayer mediaPlayer = new MediaPlayer();
    AppCompatButton startLooping, stopLooping;
    TextView textView;
    ImageView imageView;
    String position;
    int check = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_detail);
        startLooping = findViewById(R.id.startLooping);
        stopLooping = findViewById(R.id.stopLooping);
        textView=findViewById(R.id.sndPrankTxt);
        imageView=findViewById(R.id.imageView);
        startLooping.setVisibility(View.GONE);
        stopLooping.setVisibility(View.VISIBLE);
        check = 2;
        Intent intent = getIntent();
        position = intent.getStringExtra("position");
        mediaPlayer = MediaPlayer.create(this,R.raw.fart1);
        allCases(position);
        startLooping.setOnClickListener(view -> {
            check = 2;
            startLooping.setVisibility(View.GONE);
            stopLooping.setVisibility(View.VISIBLE);
            allCases(position);
        });
        stopLooping.setOnClickListener(view -> {
            check = 1;
            try {
                if (mediaPlayer != null) {
                    if (mediaPlayer.isPlaying())
                        mediaPlayer.stop();
                    mediaPlayer.release();
                    mediaPlayer = null;
                    stopLooping.setVisibility(View.GONE);
                    startLooping.setVisibility(View.VISIBLE);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
//            mediaPlayer.stop();
//            mediaPlayer.release();
//            stopLooping.setVisibility(View.GONE);
//            startLooping.setVisibility(View.VISIBLE);
        });
    }

    public void allCases(String position) {
        switch (position) {
            case "Fart1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.fart1);
                textView.setText("Fart Sound");
                imageView.setImageResource(R.drawable.fartsound);
                mediaPlayer.start();
                mediaPlayer.setLooping(true);
                break;
            case "Fart2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.fart2);
                mediaPlayer.start();
                textView.setText("Fart Sound");
                imageView.setImageResource(R.drawable.fartsound);
                mediaPlayer.setLooping(true);
                break;
            case "Fart3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.fart3);
                mediaPlayer.start();
                textView.setText("Fart Sound");
                imageView.setImageResource(R.drawable.fartsound);
                mediaPlayer.setLooping(true);
                break;
            case "Fart4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.fart4);
                mediaPlayer.start();
                textView.setText("Fart Sound");
                imageView.setImageResource(R.drawable.fartsound);
                mediaPlayer.setLooping(true);
                break;
            case "Fart5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.fart5);
                mediaPlayer.start();
                textView.setText("Fart Sound");
                imageView.setImageResource(R.drawable.fartsound);
                mediaPlayer.setLooping(true);
                break;
            case "HairClipper2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.hairclipper2);
                mediaPlayer.start();
                textView.setText("HairClipper");
                imageView.setImageResource(R.drawable.haircliper);
                mediaPlayer.setLooping(true);
                break;
            case "HairClipper3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.hairclipper3);
                mediaPlayer.start();
                textView.setText("HairClipper");
                imageView.setImageResource(R.drawable.haircliper);
                mediaPlayer.setLooping(true);
                break;
            case "HairClipper4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.hairclipper4);
                mediaPlayer.start();
                textView.setText("HairClipper");
                imageView.setImageResource(R.drawable.haircliper);
                mediaPlayer.setLooping(true);
                break;
            case "HairClipper5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.hairclipper5);
                mediaPlayer.start();
                textView.setText("HairClipper");
                imageView.setImageResource(R.drawable.haircliper);
                mediaPlayer.setLooping(true);
                break;
            case "laugh1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.laugh1);
                mediaPlayer.start();
                textView.setText("Laughing");
                imageView.setImageResource(R.drawable.claping);
                mediaPlayer.setLooping(true);
                break;
            case "laugh2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.laugh2);
                mediaPlayer.start();
                textView.setText("Laughing");
                imageView.setImageResource(R.drawable.claping);
                mediaPlayer.setLooping(true);
                break;
            case "laugh3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.laugh3);
                mediaPlayer.start();
                textView.setText("Laughing");
                imageView.setImageResource(R.drawable.claping);
                mediaPlayer.setLooping(true);
                break;
            case "laugh4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.laugh4);
                mediaPlayer.start();
                textView.setText("Laughing");
                imageView.setImageResource(R.drawable.claping);
                mediaPlayer.setLooping(true);
                break;
            case "laugh5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.laugh5);
                mediaPlayer.start();
                textView.setText("Laughing");
                imageView.setImageResource(R.drawable.claping);
                mediaPlayer.setLooping(true);
                break;
            case "airHorn1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.airhorn1);
                mediaPlayer.start();
                textView.setText("Airhorn");
                imageView.setImageResource(R.drawable.airhorn);
                mediaPlayer.setLooping(true);
                break;
            case "airHorn2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.airhorn2);
                mediaPlayer.start();
                textView.setText("Airhorn");
                imageView.setImageResource(R.drawable.airhorn);
                mediaPlayer.setLooping(true);
                break;
            case "airHorn3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.airhorn3);
                mediaPlayer.start();
                textView.setText("Airhorn");
                imageView.setImageResource(R.drawable.airhorn);
                mediaPlayer.setLooping(true);
                break;
            case "airHorn4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.airhorn4);
                mediaPlayer.start();
                textView.setText("Airhorn");
                imageView.setImageResource(R.drawable.airhorn);
                mediaPlayer.setLooping(true);
                break;
            case "airHorn5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.airhorn5);
                mediaPlayer.start();
                textView.setText("Airhorn");
                imageView.setImageResource(R.drawable.airhorn);
                mediaPlayer.setLooping(true);
                break;
            case "burp1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.burp1);
                mediaPlayer.start();
                textView.setText("Burp");
                imageView.setImageResource(R.drawable.burp);
                mediaPlayer.setLooping(true);
                break;
            case "burp2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.burp2);
                mediaPlayer.start();
                textView.setText("Burp");
                imageView.setImageResource(R.drawable.burp);
                mediaPlayer.setLooping(true);
                break;
            case "burp3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.burp3);
                mediaPlayer.start();
                textView.setText("Burp");
                imageView.setImageResource(R.drawable.burp);
                mediaPlayer.setLooping(true);
                break;
            case "burp4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.burp4);
                mediaPlayer.start();
                textView.setText("Burp");
                imageView.setImageResource(R.drawable.burp);
                mediaPlayer.setLooping(true);
                break;
            case "burp5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.burp5);
                mediaPlayer.start();
                textView.setText("Burp");
                imageView.setImageResource(R.drawable.burp);
                mediaPlayer.setLooping(true);
                break;
            case "babySneeze1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.babysneeze1);
                mediaPlayer.start();
                textView.setText("Baby Sneeze");
                imageView.setImageResource(R.drawable.babysneez);
                mediaPlayer.setLooping(true);
                break;
            case "babySneeze2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.babysneeze2);
                mediaPlayer.start();
                textView.setText("Baby Sneeze");
                imageView.setImageResource(R.drawable.babysneez);
                mediaPlayer.setLooping(true);
                break;
            case "babySneeze3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.babysneeze3);
                mediaPlayer.start();
                textView.setText("Baby Sneeze");
                imageView.setImageResource(R.drawable.babysneez);
                mediaPlayer.setLooping(true);
                break;
            case "babySneeze4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.babysneeze4);
                mediaPlayer.start();
                textView.setText("Baby Sneeze");
                imageView.setImageResource(R.drawable.babysneez);
                mediaPlayer.setLooping(true);
                break;
            case "babySneeze5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.babysneeze5);
                mediaPlayer.start();
                textView.setText("Baby Sneeze");
                imageView.setImageResource(R.drawable.babysneez);
                mediaPlayer.setLooping(true);
                break;
            case "breaking1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.breaking1);
                mediaPlayer.start();
                textView.setText("Breaking");
                imageView.setImageResource(R.drawable.break1);
                mediaPlayer.setLooping(true);
                break;
            case "breaking2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.breaking2);
                mediaPlayer.start();
                textView.setText("Breaking");
                imageView.setImageResource(R.drawable.break1);
                mediaPlayer.setLooping(true);
                break;
            case "breaking3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.breaking3);
                mediaPlayer.start();
                textView.setText("Breaking");
                imageView.setImageResource(R.drawable.break1);
                mediaPlayer.setLooping(true);
                break;
            case "breaking4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.breaking4);
                mediaPlayer.start();
                textView.setText("Breaking");
                imageView.setImageResource(R.drawable.break1);
                mediaPlayer.setLooping(true);
                break;
            case "breaking5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.breaking5);
                mediaPlayer.start();
                textView.setText("Breaking");
                imageView.setImageResource(R.drawable.break1);
                mediaPlayer.setLooping(true);
                break;

            case "doorBell1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.doorbell1);
                mediaPlayer.start();
                textView.setText("DoorBell");
                imageView.setImageResource(R.drawable.doorbell);
                mediaPlayer.setLooping(true);
                break;
            case "doorBell2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.doorbell2);
                mediaPlayer.start();
                textView.setText("DoorBell");
                imageView.setImageResource(R.drawable.doorbell);
                mediaPlayer.setLooping(true);
                break;
            case "doorBell3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.doorbell3);
                mediaPlayer.start();
                textView.setText("DoorBell");
                imageView.setImageResource(R.drawable.doorbell);
                mediaPlayer.setLooping(true);
                break;
            case "doorBell4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.doorbell4);
                mediaPlayer.start();
                textView.setText("DoorBell");
                imageView.setImageResource(R.drawable.doorbell);
                mediaPlayer.setLooping(true);
                break;
            case "doorBell5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.doorbell5);
                mediaPlayer.start();
                textView.setText("DoorBell");
                imageView.setImageResource(R.drawable.doorbell);
                mediaPlayer.setLooping(true);
                break;
            case "car1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.car1);
                mediaPlayer.start();
                textView.setText("Car");
                imageView.setImageResource(R.drawable.car);
                mediaPlayer.setLooping(true);
                break;
            case "car2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.car2);
                mediaPlayer.start();
                textView.setText("Car");
                imageView.setImageResource(R.drawable.car);
                mediaPlayer.setLooping(true);
                break;
            case "car3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.car3);
                mediaPlayer.start();
                textView.setText("Car");
                imageView.setImageResource(R.drawable.car);
                mediaPlayer.setLooping(true);
                break;
            case "car4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.car4);
                mediaPlayer.start();
                textView.setText("Car");
                imageView.setImageResource(R.drawable.car);
                mediaPlayer.setLooping(true);
                break;
            case "car5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.car5);
                mediaPlayer.start();
                textView.setText("Car");
                imageView.setImageResource(R.drawable.car);
                mediaPlayer.setLooping(true);
                break;
            case "menSneeze1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.mensneeze1);
                mediaPlayer.start();
                textView.setText("Men Sneeze");
                imageView.setImageResource(R.drawable.mansneez);
                mediaPlayer.setLooping(true);
                break;
            case "menSneeze2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.mensneeze2);
                mediaPlayer.start();
                textView.setText("Men Sneeze");
                imageView.setImageResource(R.drawable.mansneez);
                mediaPlayer.setLooping(true);
                break;
            case "menSneeze3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.mensneeze3);
                mediaPlayer.start();
                textView.setText("Men Sneeze");
                imageView.setImageResource(R.drawable.mansneez);
                mediaPlayer.setLooping(true);
                break;
            case "menSneeze4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.mensneeze4);
                mediaPlayer.start();
                textView.setText("Men Sneeze");
                imageView.setImageResource(R.drawable.mansneez);
                mediaPlayer.setLooping(true);
                break;
            case "menSneeze5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.mensneeze5);
                mediaPlayer.start();
                textView.setText("Men Sneeze");
                imageView.setImageResource(R.drawable.mansneez);
                mediaPlayer.setLooping(true);
                break;
            case "police1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this,R.raw.police1);
                mediaPlayer.start();
                textView.setText("Police");
                imageView.setImageResource(R.drawable.police);
                mediaPlayer.setLooping(true);
                break;
            case "police2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.police2);
                mediaPlayer.start();
                textView.setText("Police");
                imageView.setImageResource(R.drawable.police);
                mediaPlayer.setLooping(true);
                break;
            case "police3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.police3);
                mediaPlayer.start();
                textView.setText("Police");
                imageView.setImageResource(R.drawable.police);
                mediaPlayer.setLooping(true);
                break;
            case "police4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.police4);
                mediaPlayer.start();
                textView.setText("Police");
                imageView.setImageResource(R.drawable.police);
                mediaPlayer.setLooping(true);
                break;
            case "police5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.police5);
                mediaPlayer.start();
                textView.setText("Police");
                imageView.setImageResource(R.drawable.police);
                mediaPlayer.setLooping(true);
                break;
            case "manCough1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.mencough1);
                mediaPlayer.start();
                textView.setText("ManCough");
                imageView.setImageResource(R.drawable.mancough1);
                mediaPlayer.setLooping(true);
                break;
            case "manCough2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.mencough2);
                mediaPlayer.start();
                textView.setText("ManCough");
                imageView.setImageResource(R.drawable.mancough1);
                mediaPlayer.setLooping(true);
                break;
            case "manCough3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.mencough3);
                mediaPlayer.start();
                textView.setText("ManCough");
                imageView.setImageResource(R.drawable.mancough1);
                mediaPlayer.setLooping(true);
                break;
            case "manCough4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.mencough4);
                mediaPlayer.start();
                textView.setText("ManCough");
                imageView.setImageResource(R.drawable.mancough1);
                mediaPlayer.setLooping(true);
                break;
            case "manCough5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.mencough5);
                mediaPlayer.start();
                textView.setText("ManCough");
                imageView.setImageResource(R.drawable.mancough1);
                mediaPlayer.setLooping(true);
                break;
            case "scary1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scary1);
                mediaPlayer.start();
                textView.setText("Scary");
                imageView.setImageResource(R.drawable.scary);
                mediaPlayer.setLooping(true);
                break;
            case "scary2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scary2);
                mediaPlayer.start();
                textView.setText("Scary");
                imageView.setImageResource(R.drawable.scary);
                mediaPlayer.setLooping(true);
                break;
            case "scary3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scary3);
                mediaPlayer.start();
                textView.setText("Scary");
                imageView.setImageResource(R.drawable.scary);
                mediaPlayer.setLooping(true);
                break;
            case "scary4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scary4);
                mediaPlayer.start();
                textView.setText("Scary");
                imageView.setImageResource(R.drawable.scary);
                mediaPlayer.setLooping(true);
                break;
            case "scary5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scary5);
                mediaPlayer.start();
                textView.setText("Scary");
                imageView.setImageResource(R.drawable.scary);
                mediaPlayer.setLooping(true);
                break;
            case "womenCough1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.womencough1);
                mediaPlayer.start();
                textView.setText("Women Cough");
                imageView.setImageResource(R.drawable.womencough);
                mediaPlayer.setLooping(true);
                break;
            case "womenCough2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.womencough2);
                mediaPlayer.start();
                textView.setText("Women Cough");
                imageView.setImageResource(R.drawable.womencough);
                mediaPlayer.setLooping(true);
                break;
            case "womenCough3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.womencough3);
                mediaPlayer.start();
                textView.setText("Women Cough");
                imageView.setImageResource(R.drawable.womencough);
                mediaPlayer.setLooping(true);
                break;
            case "womenCough4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.womencough4);
                mediaPlayer.start();
                textView.setText("Women Cough");
                imageView.setImageResource(R.drawable.womencough);
                mediaPlayer.setLooping(true);
                break;
            case "womenCough5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.womencough5);
                mediaPlayer.start();
                textView.setText("Women Cough");
                imageView.setImageResource(R.drawable.womencough);
                mediaPlayer.setLooping(true);
                break;
            case "toiletFlushing1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.toiletflush1);
                mediaPlayer.start();
                textView.setText("Toilet Flushing");
                imageView.setImageResource(R.drawable.toiletflush);
                mediaPlayer.setLooping(true);
                break;
            case "toiletFlushing2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.toiletflush2);
                mediaPlayer.start();
                textView.setText("Toilet Flushing");
                imageView.setImageResource(R.drawable.toiletflush);
                mediaPlayer.setLooping(true);
                break;
            case "toiletFlushing3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.toiletflush3);
                mediaPlayer.start();
                textView.setText("Toilet Flushing");
                imageView.setImageResource(R.drawable.toiletflush);
                mediaPlayer.setLooping(true);
                break;
            case "toiletFlushing4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.toiletflush4);
                mediaPlayer.start();
                textView.setText("Toilet Flushing");
                imageView.setImageResource(R.drawable.toiletflush);
                mediaPlayer.setLooping(true);
                break;
            case "toiletFlushing5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.toiletflush5);
                mediaPlayer.start();
                textView.setText("Toilet Flushing");
                imageView.setImageResource(R.drawable.toiletflush);
                mediaPlayer.setLooping(true);
                break;
            case "hairDryer1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.hairdryer1);
                mediaPlayer.start();
                textView.setText("Hair Dryer");
                imageView.setImageResource(R.drawable.hairdryer);
                mediaPlayer.setLooping(true);
                break;
            case "hairDryer2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.hairdryer2);
                mediaPlayer.start();
                textView.setText("Hair Dryer");
                imageView.setImageResource(R.drawable.hairdryer);
                mediaPlayer.setLooping(true);
                break;
            case "hairDryer3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.hairdryer3);
                mediaPlayer.start();
                textView.setText("Hair Dryer");
                imageView.setImageResource(R.drawable.hairdryer);
                mediaPlayer.setLooping(true);
                break;
            case "hairDryer4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.hairdryer4);
                mediaPlayer.start();
                textView.setText("Hair Dryer");
                imageView.setImageResource(R.drawable.hairdryer);
                mediaPlayer.setLooping(true);
                break;
            case "hairDryer5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.hairdryer5);
                mediaPlayer.start();
                textView.setText("Hair Dryer");
                imageView.setImageResource(R.drawable.hairdryer);
                mediaPlayer.setLooping(true);
                break;
            case "scissors1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scissor1);
                mediaPlayer.start();
                textView.setText("Scissors");
                imageView.setImageResource(R.drawable.scissor);
                mediaPlayer.setLooping(true);
                break;
            case "scissors2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scissor2);
                mediaPlayer.start();
                textView.setText("Scissors");
                imageView.setImageResource(R.drawable.scissor);
                mediaPlayer.setLooping(true);
                break;
            case "scissors3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scissor3);
                mediaPlayer.start();
                textView.setText("Scissors");
                imageView.setImageResource(R.drawable.scissor);
                mediaPlayer.setLooping(true);
                break;
            case "scissors4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scissor4);
                mediaPlayer.start();
                textView.setText("Scissors");
                imageView.setImageResource(R.drawable.scissor);
                mediaPlayer.setLooping(true);
                break;
            case "scissors5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.scissor5);
                mediaPlayer.start();
                textView.setText("Scissors");
                imageView.setImageResource(R.drawable.scissor);
                mediaPlayer.setLooping(true);
                break;
            case "office1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.office1);
                mediaPlayer.start();
                textView.setText("OfficeBusiness");
                imageView.setImageResource(R.drawable.officebussines);
                mediaPlayer.setLooping(true);
                break;
            case "office2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.office2);
                mediaPlayer.start();
                textView.setText("OfficeBusiness");
                imageView.setImageResource(R.drawable.officebussines);
                mediaPlayer.setLooping(true);
                break;
            case "office3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.office3);
                mediaPlayer.start();
                textView.setText("OfficeBusiness");
                imageView.setImageResource(R.drawable.officebussines);
                mediaPlayer.setLooping(true);
                break;
            case "office4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.office4);
                mediaPlayer.start();
                textView.setText("OfficeBusiness");
                imageView.setImageResource(R.drawable.officebussines);
                mediaPlayer.setLooping(true);
                break;
            case "office5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.office5);
                mediaPlayer.start();
                textView.setText("OfficeBusiness");
                imageView.setImageResource(R.drawable.officebussines);
                mediaPlayer.setLooping(true);
                break;
            case "animalSound1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.animal1);
                textView.setText("Animal Sound");
                imageView.setImageResource(R.drawable.animalsound);
                mediaPlayer.start();
                mediaPlayer.setLooping(true);
                break;
            case "animalSound2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.animal2);
                mediaPlayer.start();
                textView.setText("Animal Sound");
                imageView.setImageResource(R.drawable.animalsound);
                mediaPlayer.setLooping(true);
                break;
            case "animalSound3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.animal3);
                mediaPlayer.start();
                textView.setText("Animal Sound");
                imageView.setImageResource(R.drawable.animalsound);
                mediaPlayer.setLooping(true);
                break;
            case "animalSound5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.animal5);
                mediaPlayer.start();
                textView.setText("Animal Sound");
                imageView.setImageResource(R.drawable.animalsound);
                mediaPlayer.setLooping(true);
                break;
            case "animalSound6":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.animal6);
                mediaPlayer.start();
                textView.setText("Animal Sound");
                imageView.setImageResource(R.drawable.animalsound);
                mediaPlayer.setLooping(true);
                break;
            case "animalSound7":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.animal7);
                mediaPlayer.start();
                textView.setText("Animal Sound");
                imageView.setImageResource(R.drawable.animalsound);
                mediaPlayer.setLooping(true);
                break;
            case "animalSound8":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.animal8);
                mediaPlayer.start();
                textView.setText("Animal Sound");
                imageView.setImageResource(R.drawable.animalsound);
                mediaPlayer.setLooping(true);
                break;
            case "blowingNose1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.blowingnose1);
                textView.setText("Blowing Nose");
                imageView.setImageResource(R.drawable.blowingnose);
                mediaPlayer.start();
                mediaPlayer.setLooping(true);
                break;
            case "blowingNose2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.blowingnose2);
                mediaPlayer.start();
                textView.setText("Blowing Nose");
                imageView.setImageResource(R.drawable.blowingnose);
                mediaPlayer.setLooping(true);
                break;
            case "blowingNose3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.blowingnose3);
                mediaPlayer.start();
                textView.setText("Blowing Nose");
                imageView.setImageResource(R.drawable.blowingnose);
                mediaPlayer.setLooping(true);
                break;
            case "blowingNose4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.blowingnose4);
                mediaPlayer.start();
                textView.setText("Blowing Nose");
                imageView.setImageResource(R.drawable.blowingnose);
                mediaPlayer.setLooping(true);
                break;
            case "blowingNose5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.blowingnose5);
                mediaPlayer.start();
                textView.setText("Blowing Nose");
                imageView.setImageResource(R.drawable.blowingnose);
                mediaPlayer.setLooping(true);
                break;
            case "doors1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.door1);
                mediaPlayer.start();
                textView.setText("Door");
                imageView.setImageResource(R.drawable.door);
                mediaPlayer.setLooping(true);
                break;
            case "doors2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.door2);
                mediaPlayer.start();
                textView.setText("Door");
                imageView.setImageResource(R.drawable.door);
                mediaPlayer.setLooping(true);
                break;
            case "doors3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.door3);
                mediaPlayer.start();
                textView.setText("Door");
                imageView.setImageResource(R.drawable.door);
                mediaPlayer.setLooping(true);
                break;
            case "doors4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.door4);
                mediaPlayer.start();
                textView.setText("Door");
                imageView.setImageResource(R.drawable.door);
                mediaPlayer.setLooping(true);
                break;
            case "doors5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.door5);
                mediaPlayer.start();
                textView.setText("Door");
                imageView.setImageResource(R.drawable.door);
                mediaPlayer.setLooping(true);
                break;
            case "tools1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.tool1);
                mediaPlayer.start();
                textView.setText("Tools");
                imageView.setImageResource(R.drawable.tools);
                mediaPlayer.setLooping(true);
                break;
            case "tools2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.tool2);
                mediaPlayer.start();
                textView.setText("Tools");
                imageView.setImageResource(R.drawable.tools);
                mediaPlayer.setLooping(true);
                break;
            case "tools3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.tool3);
                mediaPlayer.start();
                textView.setText("Tools");
                imageView.setImageResource(R.drawable.tools);
                mediaPlayer.setLooping(true);
                break;
            case "tools4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.tool4);
                mediaPlayer.start();
                textView.setText("Tools");
                imageView.setImageResource(R.drawable.tools);
                mediaPlayer.setLooping(true);
                break;
            case "tools5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.tool5);
                mediaPlayer.start();
                textView.setText("Tools");
                imageView.setImageResource(R.drawable.tools);
                mediaPlayer.setLooping(true);
                break;
            case "clocking1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.clocking1);
                mediaPlayer.start();
                textView.setText("Clocking");
                imageView.setImageResource(R.drawable.clocking);
                mediaPlayer.setLooping(true);
                break;
            case "clocking2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.clocking2);
                mediaPlayer.start();
                textView.setText("Clocking");
                imageView.setImageResource(R.drawable.clocking);
                mediaPlayer.setLooping(true);
                break;
            case "clocking3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.clocking3);
                mediaPlayer.start();
                textView.setText("Clocking");
                imageView.setImageResource(R.drawable.clocking);
                mediaPlayer.setLooping(true);
                break;
            case "clocking4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.clocking4);
                mediaPlayer.start();
                textView.setText("Clocking");
                imageView.setImageResource(R.drawable.clocking);
                mediaPlayer.setLooping(true);
                break;
            case "clocking5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.clocking5);
                mediaPlayer.start();
                textView.setText("Clocking");
                imageView.setImageResource(R.drawable.clocking);
                mediaPlayer.setLooping(true);
                break;
            case "boom1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.boom1);
                mediaPlayer.start();
                textView.setText("Boom");
                imageView.setImageResource(R.drawable.boom);
                mediaPlayer.setLooping(true);
                break;
            case "boom2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.boom2);
                mediaPlayer.start();
                textView.setText("Boom");
                imageView.setImageResource(R.drawable.boom);
                mediaPlayer.setLooping(true);
                break;
            case "boom3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.boom3);
                mediaPlayer.start();
                textView.setText("Boom");
                imageView.setImageResource(R.drawable.boom);
                mediaPlayer.setLooping(true);
                break;
            case "boom4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.boom4);
                mediaPlayer.start();
                textView.setText("Boom");
                imageView.setImageResource(R.drawable.boom);
                mediaPlayer.setLooping(true);
                break;
            case "boom5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.boom5);
                mediaPlayer.start();
                textView.setText("Boom");
                imageView.setImageResource(R.drawable.boom);
                mediaPlayer.setLooping(true);
                break;
            case "snoring1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snoring1);
                mediaPlayer.start();
                textView.setText("Snoring");
                imageView.setImageResource(R.drawable.snooeing);
                mediaPlayer.setLooping(true);
                break;
            case "snoring2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snoring2);
                mediaPlayer.start();
                textView.setText("Snoring");
                imageView.setImageResource(R.drawable.snooeing);
                mediaPlayer.setLooping(true);
                break;
            case "snoring3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snoring3);
                mediaPlayer.start();
                textView.setText("Snoring");
                imageView.setImageResource(R.drawable.snooeing);
                mediaPlayer.setLooping(true);
                break;
            case "snoring4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snoring4);
                mediaPlayer.start();
                textView.setText("Snoring");
                imageView.setImageResource(R.drawable.snooeing);
                mediaPlayer.setLooping(true);
                break;
            case "snoring5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snoring5);
                mediaPlayer.start();
                textView.setText("Snoring");
                imageView.setImageResource(R.drawable.snooeing);
                mediaPlayer.setLooping(true);
                break;
            case "gurting1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.gurgting1);
                mediaPlayer.start();
                textView.setText("Gurting");
                imageView.setImageResource(R.drawable.gurguting);
                mediaPlayer.setLooping(true);
                break;
            case "gurting2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.gurgting2);
                mediaPlayer.start();
                textView.setText("Gurting");
                imageView.setImageResource(R.drawable.gurguting);
                mediaPlayer.setLooping(true);
                break;
            case "gurting3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.gurgting3);
                mediaPlayer.start();
                textView.setText("Gurting");
                imageView.setImageResource(R.drawable.gurguting);
                mediaPlayer.setLooping(true);
                break;
            case "gurting4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.gurgting4);
                mediaPlayer.start();
                textView.setText("Gurting");
                imageView.setImageResource(R.drawable.gurguting);
                mediaPlayer.setLooping(true);
                break;
            case "gurting5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.gurgting5);
                mediaPlayer.start();
                textView.setText("Gurting");
                imageView.setImageResource(R.drawable.gurguting);
                mediaPlayer.setLooping(true);
                break;
            case "funAnime1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.funanime1);
                mediaPlayer.start();
                textView.setText("Fun Anime");
                imageView.setImageResource(R.drawable.funanime);
                mediaPlayer.setLooping(true);
                break;
            case "funAnime2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.funanime2);
                mediaPlayer.start();
                textView.setText("Fun Anime");
                imageView.setImageResource(R.drawable.funanime);
                mediaPlayer.setLooping(true);
                break;
            case "funAnime3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.funanime3);
                mediaPlayer.start();
                textView.setText("Fun Anime");
                imageView.setImageResource(R.drawable.funanime);
                mediaPlayer.setLooping(true);
                break;
            case "funAnime4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.funanime4);
                mediaPlayer.start();
                textView.setText("Fun Anime");
                imageView.setImageResource(R.drawable.funanime);
                mediaPlayer.setLooping(true);
                break;
            case "funAnime5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.funanime5);
                mediaPlayer.start();
                textView.setText("Fun Anime");
                imageView.setImageResource(R.drawable.funanime);
                mediaPlayer.setLooping(true);
                break;
            case "memeSound1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.memesound1);
                mediaPlayer.start();
                textView.setText("Meme sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "memeSound2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.memesound2);
                mediaPlayer.start();
                textView.setText("Meme sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "memeSound3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.memesound3);
                mediaPlayer.start();
                textView.setText("Meme sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "memeSound4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.memesound4);
                mediaPlayer.start();
                textView.setText("Meme sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "memeSound5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.memesound5);
                mediaPlayer.start();
                textView.setText("Meme sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "videoEffect1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.videoeffect1);
                mediaPlayer.start();
                textView.setText("Video Effect");
                imageView.setImageResource(R.drawable.videoeffect);
                mediaPlayer.setLooping(true);
                break;
            case "videoEffect2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.videoeffect2);
                mediaPlayer.start();
                textView.setText("Video Effect");
                imageView.setImageResource(R.drawable.videoeffect);
                mediaPlayer.setLooping(true);
                break;
            case "videoEffect3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.videoeffect3);
                mediaPlayer.start();
                textView.setText("Video Effect");
                imageView.setImageResource(R.drawable.videoeffect);
                mediaPlayer.setLooping(true);
                break;
            case "churchBell1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.church1);
                mediaPlayer.start();
                textView.setText("Church Bell");
                imageView.setImageResource(R.drawable.churchball);
                mediaPlayer.setLooping(true);
                break;
            case "churchBell2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.church2);
                mediaPlayer.start();
                textView.setText("Church Bell");
                imageView.setImageResource(R.drawable.churchball);
                mediaPlayer.setLooping(true);
                break;
            case "churchBell3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.church3);
                mediaPlayer.start();
                textView.setText("Church Bell");
                imageView.setImageResource(R.drawable.churchball);
                mediaPlayer.setLooping(true);
                break;
            case "churchBell4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.church4);
                mediaPlayer.start();
                textView.setText("Church Bell");
                imageView.setImageResource(R.drawable.churchball);
                mediaPlayer.setLooping(true);
                break;
            case "churchBell5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.church5);
                mediaPlayer.start();
                textView.setText("Church Bell");
                imageView.setImageResource(R.drawable.churchball);
                mediaPlayer.setLooping(true);
                break;
            case "snowBall1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snowball1);
                mediaPlayer.start();
                textView.setText("Snow Ball");
                imageView.setImageResource(R.drawable.snowball);
                mediaPlayer.setLooping(true);
                break;
            case "snowBall2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snowball2);
                mediaPlayer.start();
                textView.setText("Snow Ball");
                imageView.setImageResource(R.drawable.snowball);
                mediaPlayer.setLooping(true);
                break;
            case "snowBall3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snowball3);
                mediaPlayer.start();
                textView.setText("Snow Ball");
                imageView.setImageResource(R.drawable.snowball);
                mediaPlayer.setLooping(true);
                break;
            case "snowBall4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.snowball4);
                mediaPlayer.start();
                textView.setText("Snow Ball");
                imageView.setImageResource(R.drawable.snowball);
                mediaPlayer.setLooping(true);
                break;
            case "fireWork1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.firework1);
                mediaPlayer.start();
                textView.setText("FireWork");
                imageView.setImageResource(R.drawable.firework);
                mediaPlayer.setLooping(true);
                break;
            case "fireWork2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.firework2);
                mediaPlayer.start();
                textView.setText("FireWork");
                imageView.setImageResource(R.drawable.firework);
                mediaPlayer.setLooping(true);
                break;
            case "fireWork3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.firework3);
                mediaPlayer.start();
                textView.setText("FireWork");
                imageView.setImageResource(R.drawable.firework);
                mediaPlayer.setLooping(true);
                break;
            case "fireWork4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.firework4);
                mediaPlayer.start();
                textView.setText("FireWork");
                imageView.setImageResource(R.drawable.firework);
                mediaPlayer.setLooping(true);
                break;
            case "fireWork5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.firework5);
                mediaPlayer.start();
                textView.setText("FireWork");
                imageView.setImageResource(R.drawable.firework);
                mediaPlayer.setLooping(true);
                break;
            case "countDown1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.countdown1);
                mediaPlayer.start();
                textView.setText("CountDown");
                imageView.setImageResource(R.drawable.countdown);
                mediaPlayer.setLooping(true);
                break;
            case "countDown2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.countdown2);
                mediaPlayer.start();
                textView.setText("CountDown");
                imageView.setImageResource(R.drawable.countdown);
                mediaPlayer.setLooping(true);
                break;
            case "countDown3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.countdown3);
                mediaPlayer.start();
                textView.setText("CountDown");
                imageView.setImageResource(R.drawable.countdown);
                mediaPlayer.setLooping(true);
                break;
            case "countDown4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.countdown4);
                mediaPlayer.start();
                textView.setText("CountDown");
                imageView.setImageResource(R.drawable.countdown);
                mediaPlayer.setLooping(true);
                break;
            case "countDown5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.countdown5);
                mediaPlayer.start();
                textView.setText("CountDown");
                imageView.setImageResource(R.drawable.countdown);
                mediaPlayer.setLooping(true);
                break;
            case "cuckooClock1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.cuckoo1);
                mediaPlayer.start();
                textView.setText("CuckooClock");
                imageView.setImageResource(R.drawable.cuckooclock);
                mediaPlayer.setLooping(true);
                break;
            case "cuckooClock2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.cuckoo2);
                mediaPlayer.start();
                textView.setText("CuckooClock");
                imageView.setImageResource(R.drawable.cuckooclock);
                mediaPlayer.setLooping(true);
                break;
            case "cuckooClock3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.cuckoo3);
                mediaPlayer.start();
                textView.setText("CuckooClock");
                imageView.setImageResource(R.drawable.cuckooclock);
                mediaPlayer.setLooping(true);
                break;
            case "cuckooClock4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.cuckoo4);
                mediaPlayer.start();
                textView.setText("CuckooClock");
                imageView.setImageResource(R.drawable.cuckooclock);
                mediaPlayer.setLooping(true);
                break;
            case "cuckooClock5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.cuckoo5);
                mediaPlayer.start();
                textView.setText("CuckooClock");
                imageView.setImageResource(R.drawable.cuckooclock);
                mediaPlayer.setLooping(true);
                break;
            case "halloween1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.halloween1);
                mediaPlayer.start();
                textView.setText("Halloween");
                imageView.setImageResource(R.drawable.hallowen);
                mediaPlayer.setLooping(true);
                break;
            case "halloween2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.halloween2);
                mediaPlayer.start();
                textView.setText("Halloween");
                imageView.setImageResource(R.drawable.hallowen);
                mediaPlayer.setLooping(true);
                break;
            case "halloween3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.halloween3);
                mediaPlayer.start();
                textView.setText("Halloween");
                imageView.setImageResource(R.drawable.hallowen);
                mediaPlayer.setLooping(true);
                break;
            case "halloween4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.halloween4);
                mediaPlayer.start();
                textView.setText("Halloween");
                imageView.setImageResource(R.drawable.hallowen);
                mediaPlayer.setLooping(true);
                break;
            case "halloween5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.halloween5);
                mediaPlayer.start();
                textView.setText("Halloween");
                imageView.setImageResource(R.drawable.hallowen);
                mediaPlayer.setLooping(true);
                break;
            case "babySoundMeme1":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.babymeme1);
                mediaPlayer.start();
                textView.setText("Baby Sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "babySoundMeme2":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.babymeme2);
                mediaPlayer.start();
                textView.setText("Baby Sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "babySoundMeme3":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.babymeme3);
                mediaPlayer.start();
                textView.setText("Baby Sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "babySoundMeme4":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.babymeme4);
                mediaPlayer.start();
                textView.setText("Baby Sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;
            case "babySoundMeme5":
                mediaPlayer = MediaPlayer.create(DetailActivity.this, R.raw.babymeme5);
                mediaPlayer.start();
                textView.setText("Baby Sound");
                imageView.setImageResource(R.drawable.memesound);
                mediaPlayer.setLooping(true);
                break;

        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (check == 2) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
    }

    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }
}