package com.data.cloner.prankapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import com.data.cloner.prankapp.Adapters.BrokenScreenAdapter;
import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.models.ModelBrokenScreen;

import java.util.ArrayList;
import java.util.List;

public class BrokenScreenActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    BrokenScreenAdapter brokenScreenAdapter;
    List<ModelBrokenScreen> modelBrokenScreenList=new ArrayList<>();
    ImageView imageView2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_broken_screen);
        recyclerView = findViewById(R.id.recViewBroken);
        imageView2=findViewById(R.id.imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(BrokenScreenActivity.this,StartActivity.class);
                startActivity(intent);
            }
        });
        RecyclerView.LayoutManager mLayoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(mLayoutManager);
        modelBrokenScreenList.add(new ModelBrokenScreen(R.drawable.brokenscreen1,"Screen One"));
        modelBrokenScreenList.add(new ModelBrokenScreen(R.drawable.brokenscreen2,"Screen Two"));
        modelBrokenScreenList.add(new ModelBrokenScreen(R.drawable.brokenscreen3,"Screen Three"));
        modelBrokenScreenList.add(new ModelBrokenScreen(R.drawable.brokenscreen4,"Screen Four"));
        modelBrokenScreenList.add(new ModelBrokenScreen(R.drawable.brokenscreen5,"Screen Five"));
        modelBrokenScreenList.add(new ModelBrokenScreen(R.drawable.brokenscreen6,"Screen Six"));


        brokenScreenAdapter = new BrokenScreenAdapter(modelBrokenScreenList,this);
        recyclerView.setAdapter(brokenScreenAdapter);

    }
    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(BrokenScreenActivity.this,StartActivity.class);
        startActivity(intent);
        finish();
    }
}