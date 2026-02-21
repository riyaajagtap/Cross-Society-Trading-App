package com.example.ownermodulecst.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.example.ownermodulecst.Model.price_Model;

import com.example.ownermodulecst.R;
import com.example.ownermodulecst.UpdatePriceActivity;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

public class PriceViewHolder extends FirebaseRecyclerAdapter<price_Model, PriceViewHolder.MyViewHolderPrice> {

    FirebaseDatabase firebaseDatabase;
    Context context;
    public PriceViewHolder(@NonNull FirebaseRecyclerOptions<price_Model> options , Context context) {
        super(options);
        this.context=context;  }

    @Override
    protected void onBindViewHolder(@NonNull MyViewHolderPrice holder, int position, @NonNull price_Model model) {
        holder.setDataPrice(model);



        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { Intent intent=new Intent(context, UpdatePriceActivity.class);
                intent.putExtra("desc", model.getDesc());
                intent.putExtra("image", model.getImage());
                intent.putExtra("name", model.getName());
                intent.putExtra("price", model.getPrice());
                intent.putExtra("key", model.getKey());
                context.startActivity(intent);

            }
        });
    }

    @NonNull
    @Override
    public MyViewHolderPrice onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.sample_mainfood,parent,false);
        return new MyViewHolderPrice(view);
    }


    class MyViewHolderPrice extends RecyclerView.ViewHolder {


        TextView setDesc;
        ImageView setImage;
        TextView setName;
        TextView setPrice;

        public MyViewHolderPrice(@NonNull View itemView) {
            super(itemView);


            setDesc = itemView.findViewById(R.id.description);
            setImage = itemView.findViewById(R.id.imageview);
            setName = itemView.findViewById(R.id.name);
            setPrice = itemView.findViewById(R.id.orderPrice);

        }

        public void setDataPrice(price_Model obj) {

            setDesc.setText(obj.getDesc());
            Picasso.get().load(obj.getImage()).into(setImage);
            setName.setText(obj.getName());
            setPrice.setText(obj.getPrice());
        }
    }
}