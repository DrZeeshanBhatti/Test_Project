package com.drzeeshan.test_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int count =0;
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


        Button btnC = findViewById(R.id.btnCount);
        TextView txtC = findViewById(R.id.txtCount);

        Button btnChange = findViewById(R.id.btnChange);
        Button btnMessage = findViewById(R.id.btnMessage);

        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              count++;
              txtC.setText("" + count);
            }
        });

        btnChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Intent to change activites
                Intent intent = new Intent(MainActivity.this, NewActivity.class);

                Toast.makeText(MainActivity.this, "New Activity Loaded", Toast.LENGTH_LONG).show();
                startActivity(intent);

            }
        });

        btnMessage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "NEw Message TOAST Clicked", Toast.LENGTH_LONG).show();
            }
        });

    }
}