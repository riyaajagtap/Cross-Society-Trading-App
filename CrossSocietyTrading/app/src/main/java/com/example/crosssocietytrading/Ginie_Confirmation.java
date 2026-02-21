package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Ginie_Confirmation extends AppCompatActivity {

    TextView name,phone,desc;
    String name1,phone1,desc1;
    Button confirm,cancel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ginie_confirmation);

        name = findViewById(R.id.ginie_pro_name);
        phone = findViewById(R.id.ginie_pro_phone);
        desc = findViewById(R.id.ginie_pro_desc);

        confirm = findViewById(R.id.ginie_btn_confirm);
        cancel = findViewById(R.id.ginie_btn_cancel);

        Intent i = getIntent();
        name1 = i.getExtras().getString("name");
        phone1 = i.getExtras().getString("phone");
        desc1  =  i.getExtras().getString("desc");

        name.setText(name1);
        phone.setText(phone1);
        desc.setText(desc1);

        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Ginie_Confirmation.this, "Ginie Allocation Done, Please wait for call...", Toast.LENGTH_LONG).show();
                startActivity(new Intent(Ginie_Confirmation.this,MainActivity.class));
                finish();
            }
        });
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(Ginie_Confirmation.this, "Genie Canceled", Toast.LENGTH_LONG).show();
                startActivity(new Intent(Ginie_Confirmation.this,MainActivity.class));
                finish();
            }
        });
    }
}
