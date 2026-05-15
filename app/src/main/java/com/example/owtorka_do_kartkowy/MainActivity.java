package com.example.owtorka_do_kartkowy;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private EditText editText, editText2, editTextNumberDecimal;
    private TextView textView2;
    private SeekBar seekBar;
    private Switch aswitch;
    private RadioGroup radioGroup;
    private RadioButton radioButton1, radioButton2, radioButton3;
    private Button button;
    private ListView lista;
    private int promocja;
    private List<Ksiazka> listaKsiazek;
    private Spinner spiner;
    private ArrayAdapter<Ksiazka> arrayAdapter;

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
        editText = findViewById(R.id.editTextText);
        editText2 = findViewById(R.id.editTextText2);
        editTextNumberDecimal = findViewById(R.id.editTextNumberDecimal);
        textView2 = findViewById(R.id.textView2);
        seekBar = findViewById(R.id.seekBar);
        aswitch = findViewById(R.id.switch1);
      //  radioGroup = findViewById(R.id.radioGroup);
     //   radioButton1 = findViewById(R.id.radioButton1);
     //   radioButton2 = findViewById(R.id.radioButton2);
     //   radioButton3 = findViewById(R.id.radioButton3);
        button = findViewById(R.id.button);
        lista = findViewById(R.id.lista);
        spiner = findViewById(R.id.spiner);

        listaKsiazek = new ArrayList<>();
        arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaKsiazek);
        lista.setAdapter(arrayAdapter);


        aswitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
               if(b) {
                   textView2.setVisibility(View.GONE);
                   seekBar.setVisibility(View.GONE);
               }
               else{
                   textView2.setVisibility(View.VISIBLE);
                   seekBar.setVisibility(View.VISIBLE);
               }

            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                promocja = i;
                textView2.setText("Na promocji: "+String.valueOf(promocja)+" %");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String rodzaj = "";
          /*      if(radioButton1.isChecked()){
                    rodzaj = "Papierowa";
                }
                else if(radioButton2.isChecked()){
                    rodzaj = "Audio";
                }
                else if(radioButton3.isChecked()){
                    rodzaj = "PDF";
                }*/
                rodzaj = spiner.getSelectedItem().toString();
                String tytul = String.valueOf(editText.getText());
                String autor = String.valueOf(editText2.getText());
                Float cena = Float.parseFloat(String.valueOf(editTextNumberDecimal.getText()));

                listaKsiazek.add(new Ksiazka(tytul, rodzaj, cena, promocja, autor));
                arrayAdapter.notifyDataSetChanged();
            }
        });
     }
}