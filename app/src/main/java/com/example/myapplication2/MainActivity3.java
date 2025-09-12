package com.example.myapplication2;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    RadioGroup radioGroup;
    RadioButton radioCorrecta, radioIncorrecta1, radioIncorrecta2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        radioGroup = findViewById(R.id.radioGroup);
        radioCorrecta = findViewById(R.id.radioButtonCorrecta);
        radioIncorrecta1 = findViewById(R.id.radioButtonIncorrecta1);
        radioIncorrecta2 = findViewById(R.id.radioButtonIncorrecta2);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            radioCorrecta.setEnabled(false);
            radioIncorrecta1.setEnabled(false);
            radioIncorrecta2.setEnabled(false);

            if (checkedId == R.id.radioButtonCorrecta) {
                radioCorrecta.setBackgroundColor(Color.GREEN);
                Button btnVerVideo = findViewById(R.id.buttonVerVideo);
                btnVerVideo.setOnClickListener(v -> {
                    String url = "https://www.youtube.com/watch?v=v94Cbb76qfc";
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    startActivity(intent);
                });
            } else {
                if (checkedId == R.id.radioButtonIncorrecta1) {
                    radioIncorrecta1.setBackgroundColor(Color.RED);
                } else if (checkedId == R.id.radioButtonIncorrecta2) {
                    radioIncorrecta2.setBackgroundColor(Color.RED);
                }
                radioCorrecta.setBackgroundColor(Color.GREEN);
            }
        });
    }
}

