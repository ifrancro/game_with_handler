package com.example.threads_games_handler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView imgShirt, imgPant, imgHat;
    Button btnShirt, btnPant, btnHat, btnLimpiar;
    ProgressBar progressBarHat, progressBarShirt, progressBarPant;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean estadoHat = false;
    private boolean estadoShirt = false;
    private boolean estadoPant = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgHat = findViewById(R.id.imgGorra);
        imgShirt = findViewById(R.id.imgShirt);
        imgPant = findViewById(R.id.imgPant);

        btnHat = findViewById(R.id.btnHat);
        btnShirt = findViewById(R.id.btnShirt);
        btnPant = findViewById(R.id.btnPant);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        progressBarHat = findViewById(R.id.progressBarGorra);
        progressBarShirt = findViewById(R.id.progressBarPolera);
        progressBarPant = findViewById(R.id.progressBarPantalon);

        btnHat.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (estadoHat) return;
                estadoHat = true;
                progressBarHat.setProgress(0);
                Thread thread = new Thread(){
                    public void run(){
                        try
                        {
                            for (int i = 1; i <= 100 ; i++) {
                                Thread.sleep(50);
                                int progress = i;

                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarHat.setProgress(progress);
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBarHat.setProgress(100);
                                    estadoHat = false;

                                    imgHat.setVisibility(View.VISIBLE);
                                }
                            });
                        }
                        catch(InterruptedException e)
                        {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });

        btnShirt.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (estadoShirt) return;
                estadoShirt = true;
                progressBarShirt.setProgress(0);
                Thread thread = new Thread(){
                    public void run(){
                        try
                        {
                            for (int i = 1; i <= 100 ; i++) {
                                Thread.sleep(50);
                                int progress = i;

                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarShirt.setProgress(progress);
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBarShirt.setProgress(100);
                                    estadoShirt = false;

                                    imgShirt.setVisibility(View.VISIBLE);
                                }
                            });
                        }
                        catch(InterruptedException e)
                        {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });

        btnPant.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (estadoPant) return;
                estadoPant = true;
                progressBarPant.setProgress(0);
                Thread thread = new Thread(){
                    public void run(){
                        try
                        {
                            for (int i = 1; i <= 100 ; i++) {
                                Thread.sleep(50);
                                int progress = i;

                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarPant.setProgress(progress);
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBarPant.setProgress(100);
                                    estadoPant = false;

                                    imgPant.setVisibility(View.VISIBLE);
                                }
                            });
                        }
                        catch(InterruptedException e)
                        {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imgHat.setVisibility(View.GONE);
                imgShirt.setVisibility(View.GONE);
                imgPant.setVisibility(View.GONE);
            }
        });


    }
}