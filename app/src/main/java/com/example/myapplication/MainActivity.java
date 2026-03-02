package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        Button btn1;
        Button btn2;
        TextView text1;
        FrameLayout monCadre;
        Spinner sp1;
        ListView list;
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn1=(Button) findViewById(R.id.btn1);
        monCadre = findViewById(R.id.main);
        sp1=findViewById(R.id.spinner);
        list=findViewById(R.id.list);
        String[] fil= {"ahmed", "larabi"};
        String[] fil1= {"alger", "tizi", "El qouba", "oran", "DZ en force "};
        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,fil1);
        list.setAdapter(adapter);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, fil);
        sp1.setAdapter(adapter);
        btn2= findViewById(R.id.btn2);
        btn1.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("ResourceAsColor")
            @Override
            public void onClick(View v) {

                btn1.setVisibility(View.INVISIBLE);
                btn2.setVisibility(View.VISIBLE);
                monCadre.setBackgroundColor(R.color.white);
                Toast.makeText(MainActivity.this, "Voici le : " + btn2.getText(), Toast.LENGTH_SHORT).show();
            }
        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("ResourceAsColor")
            @Override
            public void onClick(View v) {
                btn2.setVisibility(View.INVISIBLE);
                btn1.setVisibility(View.VISIBLE);
                monCadre.setBackgroundColor(R.color.black);
                Toast.makeText(MainActivity.this," le boutton 1 "+btn1.getText(),Toast.LENGTH_SHORT).show();

            }
        });


    }
}