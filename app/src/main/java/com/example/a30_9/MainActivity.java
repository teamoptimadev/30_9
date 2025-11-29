package com.example.a30_9;



import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editVehicle, editTime;
    Button btnInsert, btnDisplay;
    ListView listParking;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editVehicle = findViewById(R.id.editVehicle);
        editTime = findViewById(R.id.editTime);
        btnInsert = findViewById(R.id.btnInsert);
        btnDisplay = findViewById(R.id.btnDisplay);
        listParking = findViewById(R.id.listParking);

        db = new DBHelper(this);

        btnInsert.setOnClickListener(v -> {
            db.insertParking(
                    editVehicle.getText().toString(),
                    editTime.getText().toString()
            );

            editVehicle.setText("");
            editTime.setText("");
        });

        btnDisplay.setOnClickListener(v -> loadParkedVehicles());
    }

    private void loadParkedVehicles() {
        Cursor c = db.getAllParkedVehicles();
        ArrayList<String> list = new ArrayList<>();

        while (c.moveToNext()) {
            String vehicle = c.getString(1);
            String time = c.getString(2);

            list.add(vehicle + " | Entry: " + time);
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);

        listParking.setAdapter(adapter);
    }
}
