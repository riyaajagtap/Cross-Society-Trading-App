package com.example.ownermodulecst;

import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;


import com.example.ownermodulecst.Model.videoModel;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;


import java.util.Random;

public class videoCreate extends AppCompatActivity {

    private static final int PICK_VIDEO=1;
    private static int id;
    VideoView videoView;
    Button button;
    ProgressBar progressBar;
    EditText editText1,editText2;
    private Uri uri;
    MediaController mediaController;
    StorageReference storageReference;
    DatabaseReference databaseReference;
    videoModel member;
    UploadTask uploadTask;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_video);


        storageReference= FirebaseStorage.getInstance().getReference("Video");
        databaseReference= FirebaseDatabase.getInstance().getReference("videos");
        member=new videoModel();

        videoView=findViewById(R.id.videoview_main);
        button=findViewById(R.id.button_upload);
        progressBar=findViewById(R.id.progress_main);
        editText1=findViewById(R.id.textview_title);
        editText2=findViewById(R.id.textview_desc);
        mediaController=new MediaController(this);
        videoView.setMediaController(mediaController);
        videoView.start();

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uploadvideo();
            }
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode==PICK_VIDEO ||  resultCode==RESULT_OK || data != null || data.getData()!=null)
        {
            uri=data.getData();
            videoView.setVideoURI(uri);

        }
    }


    public void ChooseVideo(View view) {

        Intent intent=new Intent();
        intent.setType("video/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult( intent,PICK_VIDEO);

    }

    private String getExt(Uri uri)
    {
        ContentResolver contentResolver=getContentResolver();
        MimeTypeMap mimeTypeMap= MimeTypeMap.getSingleton();
        return mimeTypeMap.getExtensionFromMimeType(contentResolver.getType(uri));
    }


   

    private void Uploadvideo()
    {
        id=id+1;
        String videoName=editText1.getText().toString();
        String videoDesc=editText2.getText().toString();

        if(uri!=null || !TextUtils.isEmpty(videoName))
        {
            progressBar.setVisibility(View.VISIBLE);
            final StorageReference reference=storageReference.child(System.currentTimeMillis() + "." + getExt(uri));
            uploadTask = reference.putFile(uri);

            Task<Uri> uriTask=uploadTask.continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
                @Override
                public Task<Uri> then(@NonNull Task<UploadTask.TaskSnapshot> task) throws Exception {
                    if(!task.isSuccessful())
                    {
                        throw task.getException();
                    }
                    return reference.getDownloadUrl();
                }
            })

                    .addOnCompleteListener(new OnCompleteListener<Uri>() {
                        @Override
                        public void onComplete(@NonNull Task<Uri> task) {

                            if(task.isSuccessful()){

                                Uri downlaodUrl= task.getResult();
                                progressBar.setVisibility(View.INVISIBLE);
                                Toast.makeText(videoCreate.this,"Data Saved",Toast.LENGTH_SHORT).show();
                                final Random myRandom = new Random();
                                String id1=String.valueOf(myRandom.nextInt(10000));

                                member.setTitle(videoName);
                                member.setDesc(videoDesc);
                                member.setUrl(downlaodUrl.toString());
                                member.setKey(id1);
                                databaseReference.child(id1).setValue(member);

                                startActivity(new Intent(getApplicationContext(),Entertainment.class));
                                finish();
                            }
                            else
                            {
                                Toast.makeText(videoCreate.this,"Failed",Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
        }else
        {
            Toast.makeText(videoCreate.this,"All Fields are Required",Toast.LENGTH_SHORT).show();
        }
    }
}


