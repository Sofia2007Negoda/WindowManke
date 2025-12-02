package com.example.window;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    }

    public void buttonClicked(View view) {
        Toast toast = Toast.makeText(MainActivity.this, "Ура! Вы выбрали третью обезьянку",
                Toast.LENGTH_SHORT);
        toast.show();
    }

    public void monkeySelected(View view) {
        Toast toast1 = Toast.makeText(MainActivity.this, "Ура! Вы выбрали первую обезьянку",
                Toast.LENGTH_SHORT);
        toast1.show();

    }

    public void monkeySelected2(View view) {
        Toast toast2 = Toast.makeText(MainActivity.this, "Ура! Вы выбрали вторую обезьянку",
                Toast.LENGTH_SHORT);
        toast2.show();
    }

}





