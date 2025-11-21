package com.example.cargamedemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    GameView gameView;

    Button rst_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        gameView=(GameView) findViewById(R.id.gameView);

        rst_btn=(Button) findViewById(R.id.rst_btn);
        rst_btn.setOnClickListener(v -> recreate());
    }
    public void onPause(){
        super.onPause();
        if (gameView != null)  gameView.pause();
    }
    public void onResume(){
        super.onResume();
        if (gameView != null)  gameView.resume();
    }
}