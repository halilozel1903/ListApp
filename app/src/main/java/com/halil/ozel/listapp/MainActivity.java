package com.halil.ozel.listapp;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Light icons on the dark app bar, dark icons on the light content at the bottom.
        EdgeToEdge.enable(this,
                SystemBarStyle.dark(Color.TRANSPARENT),
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // The data source.
        String[] months = getResources().getStringArray(R.array.months);

        // The adapter creates one row for each item of the data source.
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, months);

        ListView listView = findViewById(R.id.listView);
        listView.setAdapter(adapter);

        // Show the name of the tapped month.
        listView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, months[position], Toast.LENGTH_SHORT).show());
    }
}
