package com.example.multimedianew;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    MediaPlayer player = new MediaPlayer();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            @Override
            public void onPrepared(MediaPlayer mediaPlayer) {
                Snackbar.make(MainActivity.this.getCurrentFocus(),
                        "Stream prepared",
                        Snackbar.LENGTH_LONG).show();
                MediaPlayer.TrackInfo []t = player.getTrackInfo();
                for (MediaPlayer.TrackInfo info : t) {
                    Log.i("[PLAYER]", info.toString());
                }

            }
        });

        Button b = findViewById(R.id.btnConnect);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText txt = findViewById(R.id.textDataSource);
                try {
                    player.setDataSource(txt.getText().toString());
                    player.prepareAsync();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        findViewById(R.id.btnPlay).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SurfaceView srf = findViewById(R.id.srfVideo);
                player.setDisplay(srf.getHolder());

                player.start();
            }
        });

        findViewById(R.id.btnPause).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                player.pause();
            }
        });

        findViewById(R.id.btnStop).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                player.stop();
                player.reset();
            }
        });

    }
}