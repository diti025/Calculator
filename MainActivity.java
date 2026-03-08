package com.firstapp.firstapp;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText inputFirstNumber;
    private EditText inputSecondNumber;
    private TextView textOutput;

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
        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);

        textOutput = findViewById(R.id.outputText);
    }
    private double getFirstNumber(){
        return Double.parseDouble(inputFirstNumber.getText().toString());
    }
    private double getSecondNumber(){
        return Double.parseDouble(inputSecondNumber.getText().toString());
    }
    public void addNumbers(View view){
        double result = getFirstNumber() + getSecondNumber();
        textOutput.setText(String.valueOf(result));

    }
    public void subtractNumbers(View view){
        double result = getFirstNumber() - getSecondNumber();
        textOutput.setText(String.valueOf(result));

    }
    public void multiplyNumbers(View view){
        double result = getFirstNumber() * getSecondNumber();
        textOutput.setText(String.valueOf(result));
    }
    public void divideNumbers(View view){
        double result = getFirstNumber() / getSecondNumber();
        textOutput.setText(String.valueOf(result));

    }

}