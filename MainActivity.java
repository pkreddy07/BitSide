package com.example.bitside;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.bitside.converters.BinaryConverter;
import com.example.bitside.converters.HexConverter;
import com.example.bitside.converters.IEEE754Converter;
import com.example.bitside.converters.TwosComplementConverter;

public class MainActivity extends AppCompatActivity {

    private EditText decimalInput;
    private TextView binaryResult, twosComplementResult, ieee754Result, hexResult;
    private TextView titleText, subtitleText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupTextWatcher();
        setInitialUI();
    }

    private void initializeViews() {
        decimalInput = findViewById(R.id.decimalInput);
        binaryResult = findViewById(R.id.binaryResult);
        twosComplementResult = findViewById(R.id.twosComplementResult);
        ieee754Result = findViewById(R.id.ieee754Result);
        hexResult = findViewById(R.id.hexResult);
        titleText = findViewById(R.id.titleText);
        subtitleText = findViewById(R.id.subtitleText);
    }

    private void setInitialUI() {
        // BItSide themed styling
        titleText.setTextColor(Color.parseColor("#E50914"));
        subtitleText.setTextColor(Color.parseColor("#CCCCCC"));
        decimalInput.setBackgroundColor(Color.parseColor("#1A1A1A"));
        decimalInput.setTextColor(Color.parseColor("#00FF41"));
    }

    private void setupTextWatcher() {
        decimalInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                performConversions(s.toString());
            }
        });
    }

    private void performConversions(String input) {
        if (input.isEmpty()) {
            clearAllResults();
            return;
        }

        try {
            double number = Double.parseDouble(input);

            // Perform all conversions
            binaryResult.setText(BinaryConverter.convert(number));
            twosComplementResult.setText(TwosComplementConverter.convert(number));

            // Handle IEEE-754 conversion for float values
            if (number > Float.MAX_VALUE || number < -Float.MAX_VALUE) {
                ieee754Result.setText("Number out of float range");
            } else {
                ieee754Result.setText(IEEE754Converter.convert((float) number));
            }

            hexResult.setText(HexConverter.convert(number));

        } catch (NumberFormatException e) {
            showError("Invalid number format");
            clearAllResults();
        } catch (Exception e) {
            showError("Conversion error");
            clearAllResults();
        }
    }

    private void clearAllResults() {
        binaryResult.setText("");
        twosComplementResult.setText("");
        ieee754Result.setText("");
        hexResult.setText("");
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}