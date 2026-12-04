package com.example.quiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    String[] pytania = {"Pytanie 1","pytanie 2", "Pytanie 3" };
    int[] obrazki = {R.drawable.zad1, R.drawable.zad2, R.drawable.zad3};
    String[] odpowiedzi = {"odp1", "odp2", "odp3"};

    int[] poprawneOdp = {1, 3, 2};

    Button next;
    TextView pytanie;
    RadioButton btn1, btn2, btn3;
    RadioGroup grupa;
    ImageView zdjecie;
    int idPytanie = 0;
    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        next = findViewById(R.id.bttnDalej);
        pytanie = findViewById(R.id.pytanieTekst);
        btn1 = findViewById(R.id.pytanie1);
        btn2 = findViewById(R.id.pytanie2);
        btn3 = findViewById(R.id.pytanie3);
        zdjecie = findViewById(R.id.obrazek);
        grupa = findViewById(R.id.groupOdpowiedzi);


        next.setOnClickListener(v->{
            changeContent();
            checkAnswer();

            grupa.clearCheck();
            idPytanie++;
            if(idPytanie>=pytania.length){
                idPytanie = 0;
            }
        });
    }

    public void changeContent(){
        zdjecie.setImageResource(obrazki[idPytanie]);
        pytanie.setText(pytania[idPytanie]);
        btn1.setText(odpowiedzi[0]);
        btn2.setText(odpowiedzi[1]);
        btn3.setText(odpowiedzi[2]);
    }

    public void checkAnswer(){

        int wybranaOdp = 0;
        if(btn1.isChecked()){
            wybranaOdp = 1;
        }
        else if(btn2.isChecked()){
            wybranaOdp = 2;
        }
        else if(btn3.isChecked()){
            wybranaOdp = 3;
        }

        if(wybranaOdp == poprawneOdp[idPytanie]){
            score++;
        }
    }


}