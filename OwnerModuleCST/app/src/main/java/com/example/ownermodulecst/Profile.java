package com.example.ownermodulecst;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Profile extends AppCompatActivity {

    TextView name,email,pass,phone;
    String name_pro,email_pro,pass_pro,phone_pro;
    Button logout;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);


        name = findViewById(R.id.pro_name);
        email = findViewById(R.id.pro_email);
        pass = findViewById(R.id.pro_pass);
        phone = findViewById(R.id.pro_phone);
        logout = findViewById(R.id.btn_logout);

        FirebaseUser user =  FirebaseAuth.getInstance().getCurrentUser();
        String userEmail=user.getEmail();
        String id=userEmail.substring(0,5);
        databaseReference = FirebaseDatabase.getInstance().getReference("UsersOwnerSignIn");
        databaseReference.child(id).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                email_pro = snapshot.child("email").getValue().toString();
                name_pro = snapshot.child("name").getValue().toString();
                pass_pro = snapshot.child("password").getValue().toString();
                phone_pro = snapshot.child("phone").getValue().toString();

                name.setText(name_pro);
                email.setText(email_pro);
                pass.setText(pass_pro);
                phone.setText(phone_pro);

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(getApplicationContext(),Login.class));
                finish();
            }
        });
    }

}
