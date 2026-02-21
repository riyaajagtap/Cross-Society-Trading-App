package com.example.ownermodulecst;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.ownermodulecst.Model.price_Model;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

public class UpdatePriceActivity extends AppCompatActivity {

    ImageView setImageView;
    EditText setEditPrice,setDesc;
    TextView setPriceLabel,setNameLabel;
    String desc,img,fName,price,key;
    Button button;

    DatabaseReference databaseReference;
    price_Model member;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.price_detail_update_activity);

        setImageView=findViewById(R.id.detailImage1);
        setEditPrice = findViewById(R.id.newPrice);
        setPriceLabel = findViewById(R.id.pricelb1);
        setNameLabel = findViewById(R.id.nameLb12);
        button = findViewById(R.id.UpdateButton);


        databaseReference= FirebaseDatabase.getInstance().getReference("data");
        member=new price_Model();

        Intent intent=getIntent();
        desc = intent.getExtras().getString("desc");
        img = intent.getExtras().getString("image");
        fName=intent.getExtras().getString("name");
        price =intent.getExtras().getString("price");
        key = intent.getExtras().getString("key");


        Picasso.get().load(img).into(setImageView);
        setNameLabel.setText(fName);
        setPriceLabel.setText(price);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                member.setImage(img);
                member.setName(fName);
                member.setPrice(setEditPrice.getText().toString());
                member.setDesc(desc);
                member.setKey(key);

                databaseReference.child(key).child(fName).setValue(member);
                Toast.makeText(UpdatePriceActivity.this, "Price Changed", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(UpdatePriceActivity.this,UpdatePrice.class));
            }
        });


    }
}
