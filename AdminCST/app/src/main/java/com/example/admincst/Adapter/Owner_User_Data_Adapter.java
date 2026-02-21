package com.example.admincst.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.admincst.Model.OwnerUserDataModel;
import com.example.admincst.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.squareup.picasso.Picasso;

public class Owner_User_Data_Adapter extends FirebaseRecyclerAdapter<OwnerUserDataModel, Owner_User_Data_Adapter.MyOwner_User_Data_Adapter> {
    Context context;
    DatabaseReference databaseReference,db2;

    public Owner_User_Data_Adapter(@NonNull FirebaseRecyclerOptions<OwnerUserDataModel> options , Context context) {
        super(options);
        this.context=context;  }

    @Override
    protected void onBindViewHolder(@NonNull Owner_User_Data_Adapter.MyOwner_User_Data_Adapter holder, int position, @NonNull OwnerUserDataModel model) {
        holder.setData(model);

    }

    @NonNull
    @Override
    public Owner_User_Data_Adapter.MyOwner_User_Data_Adapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.sample_owner_user_data,parent,false);
        return new Owner_User_Data_Adapter.MyOwner_User_Data_Adapter(view);
    }

    class MyOwner_User_Data_Adapter extends RecyclerView.ViewHolder {


        TextView setName,setEmail,setPhone;


        public MyOwner_User_Data_Adapter(@NonNull View itemView) {
            super(itemView);

            setEmail = itemView.findViewById(R.id.email_user_owner);
            setPhone = itemView.findViewById(R.id.phone_num_user_owner);
            setName = itemView.findViewById(R.id.name_user_owner);
        }

        public void setData(OwnerUserDataModel obj) {

          setName.setText(obj.getName().toString());
          setEmail.setText(obj.getEmail().toString());
          setPhone.setText(obj.getPhone().toString());

        }
    }

}
