package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

public class News_Details extends AppCompatActivity {

    String desc,image,title;
    ImageView setImage;
    TextView setTitle,setDesc;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.news_detail);

        setImage = findViewById(R.id.image_news_detail);
        setDesc = findViewById(R.id.news_desc_detail);
        setTitle = findViewById(R.id.news_title_detail);


        Intent intent=getIntent();
        desc  =  intent.getExtras().getString("desc");
        image   =   intent.getExtras().getString("image");
        title = intent.getExtras().getString("title");

        setDesc.setText(desc);
        Picasso.get().load(image).into(setImage);
        setTitle.setText(title);

    }
}
