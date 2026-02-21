package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;


import com.example.crosssocietytrading.model.userData;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Register extends AppCompatActivity {

    EditText name,email,password,phone,address;
    Button register;
    TextView login;
    FirebaseAuth firebaseAuth;
    DatabaseReference databaseReference;
    ProgressBar progressBar;
    userData ud;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register1);


        name = findViewById(R.id.edit_name);
        email = findViewById(R.id.edit_email);
        password = findViewById(R.id.edit_password);
        phone = findViewById(R.id.edit_phone_number);
        address = findViewById(R.id.edit_address);
        register = findViewById(R.id.btn_register);
        login = findViewById(R.id.login_text);


        firebaseAuth= FirebaseAuth.getInstance();


        if(firebaseAuth.getCurrentUser() != null)
        {
            startActivity(new Intent(getApplicationContext(),MainActivity.class));
            finish();
        }

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Register.this, Login.class));
                overridePendingTransition(R.anim.slide_in_left,android.R.anim.slide_out_right);
                finish();
            }
        });

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String Name = name.getText().toString().trim();
                String Phone = phone.getText().toString().trim();
                String Email = email.getText().toString().trim();
                String Pass = password.getText().toString().trim();
                String Address_ = address.getText().toString().trim();

                if(TextUtils.isEmpty(Name))
                {
                    Toast.makeText(Register.this, "Enter your name", Toast.LENGTH_SHORT).show();
                    name.setError("Name is required");
                    return;
                }
                if(TextUtils.isEmpty(Email))
                {
                    email.setError("Email is required");
                    return;
                }
                if(TextUtils.isEmpty(Pass))
                {
                    password.setError("Password is required");
                    return;
                }
                if(TextUtils.isEmpty(Phone))
                {
                    phone.setError("Phone Number is required");
                    return;
                }
                if(TextUtils.isEmpty(Address_))
                {
                    Toast.makeText(Register.this, "Enter your Address", Toast.LENGTH_SHORT).show();
                    name.setError("Address is required");
                    return;
                }

                if(Phone.length() < 10 && Phone.length()>9)
                {
                    Toast.makeText(Register.this, "Enter Phone number is not valid", Toast.LENGTH_SHORT).show();
                    phone.setError("Digits are less then 10, Re-enter");
                    return;
                }
                if(Pass.length() < 6 )
                {
                    Toast.makeText(Register.this, "Enter Password is short", Toast.LENGTH_SHORT).show();
                    password.setError("Password is short, Re-enter");
                    return;
                }


                //set users details



                //register user in firebase

                firebaseAuth.createUserWithEmailAndPassword(Email,Pass).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {

                        if(task.isSuccessful())
                        {

                            Intent intent=new Intent(getApplicationContext(), Notice.class );
                            intent.putExtra("Email", Email);
                            intent.putExtra("Name", Name);
                            intent.putExtra("Pass", Pass);
                            intent.putExtra("Phone",Phone);
                            intent.putExtra("Address", Address_);
                            startActivity(intent);
                            finish();
                        }
                        else
                        {
                            Toast.makeText(Register.this,"Error !"+task.getException().getMessage(),Toast.LENGTH_SHORT).show();
                        }

                    }
                });

            }
        });

    }
}
