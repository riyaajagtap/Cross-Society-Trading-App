package com.example.admincst;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.admincst.Adapter.Owner_User_Data_Adapter;
import com.example.admincst.Model.OwnerUserDataModel;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class User_Data extends AppCompatActivity {

        RecyclerView recyclerView;
        Owner_User_Data_Adapter owner_user_data_adapter;
        @Override
        protected void onCreate(@Nullable Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.user_owner_data_main);


            recyclerView=findViewById(R.id.recyclerview_owner_user);
            recyclerView.setHasFixedSize(true);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));

            FirebaseRecyclerOptions<OwnerUserDataModel> options =
                    new FirebaseRecyclerOptions.Builder<OwnerUserDataModel>()
                            .setQuery(FirebaseDatabase.getInstance().getReference().child("UsersSignIn"), OwnerUserDataModel.class)
                            .build();

            owner_user_data_adapter =new Owner_User_Data_Adapter(options,this);
            recyclerView.setAdapter(owner_user_data_adapter);

        }

        @Override
        protected void onStart() {
            super.onStart();
            owner_user_data_adapter.startListening();
        }

        @Override
        protected void onStop() {
            super.onStop();
            owner_user_data_adapter.stopListening();
        }

    }



