package com.example.multimedianew;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;

import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    AudioRecord recorder = null;
    int bufferSizeInBytes = 0;
    Thread thread = null;

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if ((requestCode == 1234) && (grantResults[0] == PackageManager.PERMISSION_GRANTED)) {
            startRecorder();
        }
    }

    @SuppressLint("MissingPermission")
    private void startRecorder() {
        int audioSource = MediaRecorder.AudioSource.MIC;
        int sampleRateInHz = 48000;
        int channelConfig = AudioFormat.CHANNEL_IN_MONO;
        int audioFormat = AudioFormat.ENCODING_PCM_16BIT;
        bufferSizeInBytes = AudioRecord.getMinBufferSize(sampleRateInHz, channelConfig, audioFormat);

        recorder = new AudioRecord(audioSource, sampleRateInHz, channelConfig, audioFormat, bufferSizeInBytes);

        findViewById(R.id.btnStart).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (thread != null) {
                    thread.interrupt();
                    try {
                        thread.join();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                thread = new Thread() {
                    @Override
                    public void run() {
                        recorder.startRecording();
                        short []tab = new short[recorder.getBufferSizeInFrames()];
                        while (true) {
                            int readed = recorder.read(tab, 0, recorder.getBufferSizeInFrames());
                            double rms = 0.0;
                            for (short i : tab) {
                                double value = (double)i;
                                rms += value*value;
                            }
                            rms = Math.sqrt(rms);
                            rms /= (double)tab.length;
                            // Log.i("[REC]", String.format("RMS = %f", rms));
                            ProgressBar pb = findViewById(R.id.pbLevel);
                            pb.setProgress((int)rms);
                        }
                    }
                };
                thread.start();
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[] {Manifest.permission.RECORD_AUDIO}, 1234);
            return;
        }

        startRecorder();
    }
}