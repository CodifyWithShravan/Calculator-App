package com.example.mycalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    TextView tvDisplay;
    TextView tvSecondary;
    String currentInput = "";
    double firstNumber = 0;
    String action = "";
    boolean isNewOperation = true;
    DecimalFormat df = new DecimalFormat("#.##########");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);
        tvSecondary = findViewById(R.id.tvSecondary);
    }

    // Handle number button clicks
    public void numberClick(View view) {
        Button button = (Button) view;
        String digit = button.getText().toString();

        if (isNewOperation) {
            currentInput = digit;
            isNewOperation = false;
        } else {
            // Prevent multiple leading zeros
            if (currentInput.equals("0") && !digit.equals(".")) {
                currentInput = digit;
            } else {
                currentInput += digit;
            }
        }

        tvDisplay.setText(currentInput);
    }

    // Handle decimal point
    public void decimalClick(View view) {
        if (isNewOperation) {
            currentInput = "0.";
            isNewOperation = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        tvDisplay.setText(currentInput);
    }

    // Handle operator clicks (+, -, ×, ÷, %)
    public void operatorClick(View view) {
        Button button = (Button) view;
        String operator = button.getText().toString();

        if (currentInput.isEmpty() && firstNumber == 0) {
            return;
        }

        // If there's already an operation pending, calculate it first
        if (!action.isEmpty() && !isNewOperation) {
            calculateClick(null);
        }

        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
        }

        // Convert symbols to internal operators
        switch (operator) {
            case "÷":
                action = "/";
                break;
            case "×":
                action = "*";
                break;
            case "−":
                action = "-";
                break;
            default:
                action = operator;
                break;
        }

        // Display the operation in secondary text
        String displayOperator = operator;
        tvSecondary.setText(df.format(firstNumber) + " " + displayOperator);

        isNewOperation = true;
    }

    // Calculate the result
    public void calculateClick(View view) {
        if (currentInput.isEmpty() || action.isEmpty()) {
            return;
        }

        double secondNumber = Double.parseDouble(currentInput);
        double result = 0;
        boolean error = false;

        switch (action) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } else {
                    tvDisplay.setText("Error");
                    error = true;
                }
                break;
            case "%":
                result = firstNumber % secondNumber;
                break;
        }

        if (!error) {
            // Format the result to remove unnecessary decimal places
            String formattedResult = df.format(result);
            tvDisplay.setText(formattedResult);
            currentInput = formattedResult;

            // Clear secondary display
            tvSecondary.setText("");
        }

        firstNumber = result;
        action = "";
        isNewOperation = true;
    }

    // Clear all
    public void clearClick(View view) {
        currentInput = "";
        firstNumber = 0;
        action = "";
        isNewOperation = true;
        tvDisplay.setText("0");
        tvSecondary.setText("");
    }

    // Backspace function
    public void backspaceClick(View view) {
        if (!currentInput.isEmpty() && !isNewOperation) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);

            if (currentInput.isEmpty()) {
                tvDisplay.setText("0");
            } else {
                tvDisplay.setText(currentInput);
            }
        }
    }
}