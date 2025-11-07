package com.example.wyswietlanie;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView textViewPunkty;
    private ImageButton imageButtonDoGory;
    private ImageButton imageButtonWDol;
    private int liczbaPunktow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Log.i("CZAS ZYCIA", "uruchomiono oncreate");
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textViewPunkty = findViewById(R.id.textView);
        imageButtonDoGory = findViewById(R.id.imageButton);
        imageButtonWDol = findViewById(R.id.imageButton3);

        imageButtonDoGory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                liczbaPunktow++;
                textViewPunkty.setText(Integer.toString(liczbaPunktow));
            }
        });
        imageButtonWDol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                liczbaPunktow--;
                textViewPunkty.setText(Integer.toString(liczbaPunktow));
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("CZAS ZYCIA", "uruchomiono onstart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("CZAS ZYCIA", "uruchomiono onresume");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("CZAS ZYCIA", "uruchomiono onstop");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("CZAS ZYCIA", "uruchomiono onpause");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("CZAS ZYCIA", "uruchomiono ondestroy");
    }
}