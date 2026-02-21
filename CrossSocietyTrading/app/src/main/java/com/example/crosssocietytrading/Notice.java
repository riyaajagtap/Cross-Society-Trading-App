package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.crosssocietytrading.model.userData;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Notice extends AppCompatActivity {

    CheckBox t1;
    Button b1;
    String name,pass,phone,address,email,uid;
    userData ud;
    DatabaseReference databaseReference;
    FirebaseAuth firebaseAuth;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notice);


        ud = new userData();

        Intent intent = getIntent();
         name = intent.getExtras().getString("Name");
         email = intent.getExtras().getString("Email");
         pass = intent.getExtras().getString("Pass");
         address = intent.getExtras().getString("Address");
         phone = intent.getExtras().getString("Phone");


        t1 = findViewById(R.id.checkbox1);
        b1 = findViewById(R.id.SubmitButton);

        firebaseAuth= FirebaseAuth.getInstance();
        FirebaseUser user =  FirebaseAuth.getInstance().getCurrentUser();
        uid = user.getUid();

        databaseReference= FirebaseDatabase.getInstance().getReference("UsersSignIn");

        t1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submit();
            }
        });

    }

    void submit()
    {
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ud.setEmail(email);
                ud.setName(name);
                ud.setPassword(pass);
                ud.setPhone(phone);
                ud.setAddress(address);
                ud.setUid(uid);


                //String id=Email.substring(0,5);
                String id= uid;
                databaseReference.child(id).setValue(ud);

                Toast.makeText(Notice.this,"Welcome to Cross Trading Platform",Toast.LENGTH_LONG).show();
                startActivity(new Intent(getApplicationContext(),MainActivity.class));
                finish();
            }
        });
    }
}
