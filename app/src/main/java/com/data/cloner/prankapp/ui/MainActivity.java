package com.data.cloner.prankapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;

import com.data.cloner.prankapp.Adapters.Adapter;
import com.data.cloner.prankapp.ItemClickListener;
import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.favorite.AppPreference;
import com.data.cloner.prankapp.favorite.PreferenceManagers;
import com.data.cloner.prankapp.models.Model;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Adapter adapter;
    RecyclerView recyclerView;
    ArrayList<Model> modelArrayList = new ArrayList<>();
    CharSequence search = "";
    CardView searchCard;
    EditText searchView;
    ItemClickListener itemClickListener;
    ImageView imageView2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.recView);
        searchView = findViewById(R.id.search_bar);
        searchCard = findViewById(R.id.searchCard);
        searchCard.setVisibility(View.VISIBLE);
        searchView.setVisibility(View.VISIBLE);
        imageView2=findViewById(R.id.imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,StartActivity.class);
                startActivity(intent);
            }
        });
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("MyPref", 0);
        PreferenceManagers preferenceManager = new PreferenceManagers(sharedPreferences);
        AppPreference appPreferences = new AppPreference(preferenceManager);
        RecyclerView.LayoutManager mLayoutManager = new GridLayoutManager(this, 2);
        itemClickListener=new ItemClickListener() {
            @Override
            public void onClick(int position, String value) {
                Intent intent = new Intent(MainActivity.this, SubCategoryActivity.class);
                intent.putExtra("pos",value);
                startActivity(intent);
//                Toast.makeText(view.getContext(), "position we got is :" + modelArrayList.get(position).getCategoryName(), Toast.LENGTH_SHORT).show();

                // Display toast

            }
        };

//        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this, RecyclerView.VERTICAL, false);
        recyclerView.setLayoutManager(mLayoutManager);
        modelArrayList.add(new Model("Fart Sound", R.drawable.fartsound));
        modelArrayList.add(new Model("Hair Clipper", R.drawable.hairclipper));
        modelArrayList.add(new Model("Laughing And Clapping", R.drawable.clapping));
        modelArrayList.add(new Model("Airhorn", R.drawable.airhorn));
        modelArrayList.add(new Model("Burp", R.drawable.burp));
        modelArrayList.add(new Model("Breaking", R.drawable.break1));
        modelArrayList.add(new Model("Baby Sneeze", R.drawable.babysneez));
        modelArrayList.add(new Model("Door Bell", R.drawable.doorbell));
        modelArrayList.add(new Model("Car", R.drawable.car));
        modelArrayList.add(new Model("Men Sneeze", R.drawable.mansneez));
        modelArrayList.add(new Model("Police", R.drawable.police));
        modelArrayList.add(new Model("Man Cough", R.drawable.mancough1));
        modelArrayList.add(new Model("Scary", R.drawable.scary));
        modelArrayList.add(new Model("Women Cough", R.drawable.womencough));
        modelArrayList.add(new Model("Toilet Flushing", R.drawable.toiletflush));
        modelArrayList.add(new Model("Hair Dryer", R.drawable.hairdryer));
        modelArrayList.add(new Model("Scissors", R.drawable.scissor));
        modelArrayList.add(new Model("Business and Office", R.drawable.officebussines));
        modelArrayList.add(new Model("Animal Sound", R.drawable.animalsound));
        modelArrayList.add(new Model("Blowing Nose", R.drawable.blowingnose));
        modelArrayList.add(new Model("Doors", R.drawable.door));
        modelArrayList.add(new Model("Tools", R.drawable.tools));
        modelArrayList.add(new Model("Clocking", R.drawable.clocking));
        modelArrayList.add(new Model("Boom", R.drawable.boom));
        modelArrayList.add(new Model("Snoring", R.drawable.snooeing));
        modelArrayList.add(new Model("Gurgting", R.drawable.gurguting));
        modelArrayList.add(new Model("Fun Anime", R.drawable.funanime));
        modelArrayList.add(new Model("Meme Sound", R.drawable.memesound));
        modelArrayList.add(new Model("Baby Sound Meme", R.drawable.memesound));
        modelArrayList.add(new Model("Video effect", R.drawable.videoeffect));
        modelArrayList.add(new Model("Church Bell", R.drawable.churchball));
        modelArrayList.add(new Model("Snowball", R.drawable.snowball));
        modelArrayList.add(new Model("FireWork", R.drawable.firework));
        modelArrayList.add(new Model("Countdown", R.drawable.countdown));
        modelArrayList.add(new Model("Cuckoo Clock", R.drawable.cuckooclock));
        modelArrayList.add(new Model("Halloween", R.drawable.hallowen));
        adapter = new Adapter(modelArrayList, this, appPreferences,itemClickListener);

        recyclerView.setAdapter(adapter);
        searchView.addTextChangedListener(new TextWatcher() {
                                              @Override
                                              public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                                              }

                                              @Override
                                              public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                                                  adapter.getFilter().filter(charSequence);
                                                  search = charSequence;
//                return false;
                                                  adapter.notifyDataSetChanged();
                                              }

                                              @Override
                                              public void afterTextChanged(Editable editable) {
                                              }
                                          }
        );

    }
    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }
}