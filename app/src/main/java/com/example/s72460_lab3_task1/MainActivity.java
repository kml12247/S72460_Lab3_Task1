package com.example.s72460_lab3_task1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

// Handler for the delayed Toast message
import android.os.Handler;
import android.os.Looper;

public class MainActivity extends AppCompatActivity {

    private EditText edtName;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        txtResult = findViewById(R.id.txtResult);
    }

    // Method linked to the "Say Hello" XML button
    public void sayHello(View view) {
        String name = edtName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
        } else {
            txtResult.setText("Hello, " + name + "!"); // Added a space for better formatting
        }
    }

    // Method linked to the "Clear" XML button (c. Write implementation)
    public void clearText(View view) {
        // i. Clear edtName
        edtName.setText("");

        // ii. Clear txtResult
        txtResult.setText("");

        // iii. Called Toast with message "Cleared" in 2 seconds
        // Use a Handler to post a delayed action to the main (UI) thread
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(MainActivity.this, "Cleared", Toast.LENGTH_SHORT).show();
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }
}