package com.example.admincst;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.admincst.Model.News_model;
import com.example.admincst.Model.News_model_for_owner;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

public class News_Details extends AppCompatActivity {

    String desc,image,title;
    ImageView setImage;
    TextView setTitle,setDesc;
    Button valid,invalid;
    DatabaseReference databaseReference,databaseReference1,db2,db3;
    News_model_for_owner news_model;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.news_detail);

        setImage = findViewById(R.id.image_news_detail);
        setDesc = findViewById(R.id.news_desc_detail);
        setTitle = findViewById(R.id.news_title_detail);
        valid = findViewById(R.id.validNews);
        invalid = findViewById(R.id.invalidNews);

        Intent intent=getIntent();
        desc  =  intent.getExtras().getString("desc");
        image   =   intent.getExtras().getString("image");
        title = intent.getExtras().getString("title");

        databaseReference= FirebaseDatabase.getInstance().getReference("News");

        databaseReference1= FirebaseDatabase.getInstance().getReference("NewsForOwner");
        news_model = new News_model_for_owner();

        setDesc.setText(desc);
        Picasso.get().load(image).into(setImage);
        setTitle.setText(title);

        valid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                news_model.setTitle(title);
                news_model.setDescription(desc);
                news_model.setImage(image);
                news_model.setStatus("Accepted");

                databaseReference.child(title).setValue(news_model);
                databaseReference1.child(title).setValue(news_model);

                db2= FirebaseDatabase.getInstance().getReference("NewsFromOwner").child(title);
                db2.removeValue();
                startActivity(new Intent(getApplicationContext(),MainActivity.class));
                finish();
            }
        });
        invalid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                news_model.setTitle(title);
                news_model.setDescription(desc);
                news_model.setImage(image);
                news_model.setStatus("Rejected");

                databaseReference1.child(title).setValue(news_model);
                db3 = FirebaseDatabase.getInstance().getReference("NewsFromOwner").child(title);
                db3.removeValue();
                startActivity(new Intent(getApplicationContext(),MainActivity.class));
                finish();
            }
        });

    }
}
