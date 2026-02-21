package com.example.admincst;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button update_news,verify_videos,verify_owner,user_data,owner_data,owners_documents;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        update_news = findViewById(R.id.update_news);
        verify_videos = findViewById(R.id.verify_videos);
        verify_owner = findViewById(R.id.user_news);
        user_data = findViewById(R.id.user_data);
        owner_data = findViewById(R.id.owners_data);
        owners_documents = findViewById(R.id.owners_docs);


        update_news.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,Update_News.class));
            }
        });

        verify_videos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,Verify_Videos.class));
            }
        });

        verify_owner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,Verify_Owner_News.class));
            }
        });



        user_data.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,User_Data.class));
            }
        });

        owner_data.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,Owner_Data.class));
            }
        });

        owners_documents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,Owner_Docs.class));
            }
        });





    }
}