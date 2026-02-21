package com.example.admincst.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.admincst.Model.News_model;
import com.example.admincst.Model.videoModel;
import com.example.admincst.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

import java.util.Random;


public class NewsAdapter extends FirebaseRecyclerAdapter<News_model, NewsAdapter.MyNewsAdapter> {

    Context context;
    DatabaseReference databaseReference,db2;

    public NewsAdapter(@NonNull FirebaseRecyclerOptions<News_model> options , Context context) {
        super(options);
        this.context=context;  }

    @Override
    protected void onBindViewHolder(@NonNull NewsAdapter.MyNewsAdapter holder, int position, @NonNull News_model model) {
        holder.setData(model);



        db2 = FirebaseDatabase.getInstance().getReference().child("NewsHistory");

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                new AlertDialog.Builder(context)
                        .setTitle("Remove News")
                        .setMessage("Are you sure to remove this News?")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int i) {

                                videoModel vm = new videoModel();

                                vm.setDesc(model.getDescription());
                                vm.setTitle(model.getTitle());
                                vm.setUrl(model.getImage());

                                db2.child(model.getTitle()).setValue(vm);

                                databaseReference = FirebaseDatabase.getInstance().getReference()
                                        .child("News").child(model.getTitle());
                                databaseReference.removeValue();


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
    public NewsAdapter.MyNewsAdapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.news_sample,parent,false);
        return new NewsAdapter.MyNewsAdapter(view);
    }


    class MyNewsAdapter extends RecyclerView.ViewHolder {

        ImageView setImage;
        TextView setName;

        public MyNewsAdapter(@NonNull View itemView) {
            super(itemView);
            setImage = itemView.findViewById(R.id.news_image);
            setName = itemView.findViewById(R.id.news_title);
        }

        public void setData(News_model obj) {

            Picasso.get().load(obj.getImage()).into(setImage);
            setName.setText(obj.getTitle());

        }
    }
}

