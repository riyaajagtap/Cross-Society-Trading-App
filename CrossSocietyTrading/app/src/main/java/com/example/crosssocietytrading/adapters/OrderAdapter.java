package com.example.crosssocietytrading.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.R;
import com.example.crosssocietytrading.model.order_detail_model;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class OrderAdapter extends FirebaseRecyclerAdapter<order_detail_model, OrderAdapter.MyOrderAdapter> {
    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference,db;

    int price;
    String id;
    Context context;
    ArrayList<String> arrayOfList = new ArrayList<String>();



    FirebaseUser user =  FirebaseAuth.getInstance().getCurrentUser();
    String id1 = user.getUid();





    public OrderAdapter(@NonNull FirebaseRecyclerOptions<order_detail_model> options , Context context, String id) {
        super(options);
        this.context=context;
        this.id = id;
    }

    @Override
    protected void onBindViewHolder(@NonNull OrderAdapter.MyOrderAdapter holder, int position, @NonNull order_detail_model model) {

        holder.setData(model);

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                new AlertDialog.Builder(context)
                        .setTitle("Delete Item")
                        .setMessage("Are you sure to delete this item?")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int i) {

                                databaseReference = FirebaseDatabase.getInstance().getReference()
                                        .child("OrdersDetails").child(id).child(model.getOrderId()+model.getPerson());
                                databaseReference.removeValue();

                                db = FirebaseDatabase.getInstance().getReference().child("Orders_For_Owner").child(model.getKey()).child(model.getOrderId()+model.getPerson());
                                db.removeValue();

                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int i) {

                            }
                        }).show();

                return false;
            }
        });

    }

    @NonNull
    @Override
    public MyOrderAdapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.order_sample,parent,false);
        return new OrderAdapter.MyOrderAdapter(view);
    }


    class MyOrderAdapter extends RecyclerView.ViewHolder {


        TextView setOrderNumber,setDesc;
        ImageView setImage;
        TextView setName;
        TextView setPrice;

        public MyOrderAdapter(@NonNull View itemView) {
            super(itemView);


            setOrderNumber = itemView.findViewById(R.id.orderNumber);
            setImage = itemView.findViewById(R.id.orderimage);
            setName = itemView.findViewById(R.id.orderItemName);
            setPrice = itemView.findViewById(R.id.money);
            setDesc = itemView.findViewById(R.id.description1);

        }

        public void setData(order_detail_model obj) {



            setOrderNumber.setText(obj.getOrderId());
            setDesc.setText(obj.getDesc());
            Picasso.get().load(obj.getImage()).into(setImage);
            setName.setText(obj.getName());
            setPrice.setText(obj.getPrice());
        }
    }
}
