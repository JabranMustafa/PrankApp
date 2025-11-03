package com.data.cloner.prankapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.data.cloner.prankapp.Adapters.Adapter;
import com.data.cloner.prankapp.ItemClickListener;
import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.favorite.AppPreference;

import com.data.cloner.prankapp.favorite.PreferenceManagers;
import com.data.cloner.prankapp.models.Model;


import java.util.ArrayList;

public class ShowFavouriteItem extends AppCompatActivity {
    private RecyclerView recyclerView;
    private TextView noFavtsTV;
    Adapter adapter;
    AppPreference appPreferences;
    ArrayList<Model> modelArrayList;
    ItemClickListener itemClickListener;
    ImageView imageView2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_show_favourite_item);
        recyclerView = findViewById(R.id.recycler_view);
        noFavtsTV = findViewById(R.id.no_favt_text);
        imageView2=findViewById(R.id.imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ShowFavouriteItem.this,StartActivity.class);
                startActivity(intent);
            }
        });
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("MyPref", 0);
        PreferenceManagers preferenceManager = new PreferenceManagers(sharedPreferences);
        appPreferences = new AppPreference(preferenceManager);

        itemClickListener=new ItemClickListener() {
            @Override
            public void onClick(int position, String value) {

                switch (value) {
                    case "Fart Sound":
                    case "Laughing And Clapping":

                    case "Airhorn":
                    case "Hair Clipper":

                    case "Burp":

                    case "Breaking":

                    case "Baby Sneeze":

                    case "Door Bell":

                    case "Car":

                    case "Men Sneeze":

                    case "Police":

                    case "Man Cough":

                    case "Scary":

                    case "Women Cough":

                    case "Toilet Flushing":

                    case "Hair Dryer":

                    case "Business and Office":

                    case "Animal Sound":

                    case "Blowing Nose":

                    case "Doors":

                    case "Tools":

                    case "Clocking":

                    case "Boom":

                    case "Snoring":

                    case "Gurgting":

                    case "Fun Anime":

                    case "Meme Sound":

                    case "Baby Sound Meme":

                    case "Video effect":

                    case "Church Bell":

                    case "Snowball":

                    case "FireWork":

                    case "Countdown":

                    case "Cuckoo Clock":

                    case "Halloween":

                    case "Scissors":
                        Intent intent = new Intent(ShowFavouriteItem.this, SubCategoryActivity.class);
                        intent.putExtra("pos",value);
                        startActivity(intent);
                        break;
                    default:
                        Intent intent2 = new Intent(ShowFavouriteItem.this, DetailActivity.class);
                        intent2.putExtra("position",value);
                        startActivity(intent2);
                        break;
                }

            }
        };
        modelArrayList = appPreferences.getFavouriteCardList();
        adapter = new Adapter((ArrayList<Model>) modelArrayList, this, appPreferences,itemClickListener);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));

        fetchData();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void fetchData() {

      if (modelArrayList != null && modelArrayList.size() > 0) {
            showNoFavtText(false);
            recyclerView.setAdapter(adapter);
            adapter.notifyDataSetChanged();
        }
        else {
            showNoFavtText(true);
        }
    }

    private void showNoFavtText(boolean show) {
        noFavtsTV.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerView.setVisibility(show ? View.GONE : View.VISIBLE);
    }
    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(ShowFavouriteItem.this,StartActivity.class);
        startActivity(intent);
        finish();
    }
}
