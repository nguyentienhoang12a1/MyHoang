package com.example.myhoang;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
//    Luyen 1
//    EditText editText;
//    Button btnGreen;
//    TextView tvResult;

//    Luyen 2
    TextView textView;
    EditText editTextA, editTextB;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
//        Luyen 1
        /*setContentView(R.layout.activity_main);
        editText = findViewById(R.id.editText);
        btnGreen = findViewById(R.id.btnGreen);
        tvResult = findViewById(R.id.tvResult);
        btnGreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editText.getText().toString();
                tvResult.setText("xin chao " + name + "!");
            }
        }); */

//        Luyen 2
        /*setContentView((R.layout.activity_main));
        editTextA = findViewById(R.id.editTextA);
        editTextB = findViewById(R.id.editTextB);
        textView = findViewById(R.id.TextViewKetQua);
        button = findViewById(R.id.buttonTinh);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    float a = Float .parseFloat(editTextA.getText().toString());
                    float b = Float.parseFloat(editTextB.getText().toString());
                    float Cong = a + b;
                    float Tru = a - b;
                    float Nhan = a * b;
                    float Chia = a / b;
                    String result = "Ket qua:\n" +
                            "Cong: " + Cong + "\n" +
                            "Tru: " + Tru + "\n" +
                            "Nhan: " + Nhan + "\n" +
                            "Chia: " + Chia + "\n";
                    textView.setText(result);
                }catch (NumberFormatException e){
                    textView.setText("Vui long nhap lai so cho dung dinh dang");
                }
            }
        });*/

//        Luyen 3

    }
}