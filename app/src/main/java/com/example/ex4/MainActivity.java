package com.example.ex4; // Replace with your actual package name

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etUnits, etContact;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etUnits = findViewById(R.id.etUnits);
        etContact = findViewById(R.id.etContact);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateAndSendBill();
            }
        });
    }

    private void calculateAndSendBill() {
        String customerName = etName.getText().toString().trim();
        String contactNumber = etContact.getText().toString().trim();
        String unitsStr = etUnits.getText().toString().trim();

        if (customerName.isEmpty() || contactNumber.isEmpty() || unitsStr.isEmpty()) {
            Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show();
            return;
        }

        double unitsConsumed;
        try {
            unitsConsumed = Double.parseDouble(unitsStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid units", Toast.LENGTH_SHORT).show();
            return;
        }

        double totalBill = unitsConsumed * 1.5; // ₹1.5 per unit

        // Professional SMS template
        String billMessage = "⚡ Hello " + customerName + ",\n\n" +
                "Your electricity usage this month: " + unitsConsumed + " units\n" +
                "Total Bill Amount: ₹" + totalBill + "\n\n" +
                "Thank you for your payment! ✅\n- Your Electricity Provider";

        // Display on screen
        tvResult.setText(billMessage);

        // Send SMS via messaging app
        sendSms(contactNumber, billMessage);
    }

    private void sendSms(String phoneNumber, String message) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("smsto:" + phoneNumber));  // This ensures only SMS apps respond
        intent.putExtra("sms_body", message);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "No messaging app found", Toast.LENGTH_SHORT).show();
        }
    }
}