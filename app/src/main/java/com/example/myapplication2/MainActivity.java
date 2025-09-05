package com.example.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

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
}
