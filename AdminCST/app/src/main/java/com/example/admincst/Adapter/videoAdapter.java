package com.example.admincst.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.admincst.Model.videoModel;
import com.example.admincst.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Random;

public class videoAdapter extends FirebaseRecyclerAdapter<videoModel, videoAdapter.myviewholder> {

    DatabaseReference databaseReference;
    DatabaseReference db1,db2;
    String id2;
    Context context;

    public videoAdapter(@NonNull FirebaseRecyclerOptions<videoModel> options, Context context) {
        super(options);
        this.context = context;
    }

    @Override
    protected void onBindViewHolder(@NonNull myviewholder holder, int position, @NonNull videoModel model) {
        holder.setdata(model);
        db1 = FirebaseDatabase.getInstance().getReference().child("User Videos");
        db2 = FirebaseDatabase.getInstance().getReference().child("User Videos Invalid");

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                new AlertDialog.Builder(context)
                        .setTitle("Valid Item")
                        .setMessage("Are you sure to Upload this item?")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int i) {
                                videoModel vm = new videoModel();

                                vm.setDesc(model.getDesc());
                                vm.setTitle(model.getTitle());
                                vm.setUrl(model.getUrl());

                                vm.setValid("Authenticated Valid");


                                Random myRandom = new Random();
                                id2 = String.valueOf(myRandom.nextInt(1000000));
                                vm.setKey(id2);

                                db1.child(id2).setValue(vm);

                                databaseReference = FirebaseDatabase.getInstance().getReference()
                                        .child("videos").child(model.getKey());
                                databaseReference.removeValue();

                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int i) {

                                videoModel vmi = new videoModel();

                                vmi.setDesc(model.getDesc());
                                vmi.setTitle(model.getTitle());
                                vmi.setUrl(model.getUrl());
                                vmi.setKey(id2);
                                vmi.setValid("Authenticated Invalid");

                                db2.child(id2).setValue(vmi);

                                databaseReference = FirebaseDatabase.getInstance().getReference()
                                        .child("videos").child(model.getKey());
                                databaseReference.removeValue();
                            }
                        }).show();

                return false;
            }
        });


    }

    @NonNull
    @Override
    public myviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.single_video_row,parent,false);
        return new myviewholder(view);
    }

    class myviewholder extends RecyclerView.ViewHolder
    {

        VideoView videoView;
        TextView title, desc;
        ProgressBar pBar;


        public myviewholder(@NonNull View itemView)
        {
            super(itemView);

            videoView = itemView.findViewById(R.id.videoView);
            title = itemView.findViewById(R.id.textVideoTitle);
            desc = itemView.findViewById(R.id.textVideoDescription);
            pBar = itemView.findViewById(R.id.videoProgressBar);
        }

        void setdata(videoModel obj)
        {
            videoView.setVideoPath(obj.getUrl());
            title.setText(obj.getTitle());
            desc.setText(obj.getDesc());

            videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    pBar.setVisibility(View.INVISIBLE);
                    mp.start();
                }
            });

            videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    mp.start();
                }
            });
        }
    }
}


