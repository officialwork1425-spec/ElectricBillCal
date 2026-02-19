package com.example.newhomework5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    EditText edText;
    TextView tvResul;
    Button button;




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

        edText = findViewById(R.id.edText);
        tvResul = findViewById(R.id.tvResult);
        button = findViewById(R.id.button);


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String sUnit = edText.getText().toString();
                float units = Float.parseFloat(sUnit);
                float bills = 0;



                if (units <=50) bills = (float) (units*0.50);
                else if (units <=150) bills = (float) (float) (25+ ( units -50) *0.75);
                else if (units <= 250) bills = (float) ((float) 25+75+ (units -150)*1.20);
                else bills= (float) ((float) (float) 25+75+120 + (  units-250*1.50));


                bills = (float) (bills+bills * 0.20);

                 tvResul.setText("Total Current bill = " + bills + " Taka ");





            }
        });




















    }
}