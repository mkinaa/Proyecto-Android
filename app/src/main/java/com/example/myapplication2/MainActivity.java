package com.example.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        );

        setContentView(R.layout.activity_main);

        Music.startMusic(this);

        // Ajuste de padding para barras del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button button = findViewById(R.id.button);
        Button button2 = findViewById(R.id.button2);

        button.setOnClickListener(v -> {
            Toast.makeText(this, "Hiciste click en jugar", Toast.LENGTH_SHORT).show();
            Intent objI = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(objI);
        });

        button2.setOnClickListener(v ->
                Toast.makeText(this, "Hiciste click en opciones", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    protected void onPause() {
        super.onPause();
        Music.pauseMusic();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Music.resumeMusic();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Music.stopMusic();
    }
}


