package com.alon.applicationalon;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import android.content.res.ColorStateList;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {



    private int secretNumber;
    private int attempts = 0;
    private EditText etGuess;
    private Button btnGuess;
    private TextView tvMessage;
    private Button btnPlayAgain;
    private TextView tvAttempts;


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




        etGuess = findViewById(R.id.etGuess);
        btnGuess = findViewById(R.id.btnGuess);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        tvMessage = findViewById(R.id.tvMessage);
        tvAttempts= findViewById(R.id.tvAttempts);

        startNewGame();

        btnGuess.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String userText = etGuess.getText().toString();

                // בדיקה שהתיבה לא ריקה
                if (userText.isEmpty()) {
                    tvMessage.setText("אנא הכנס מספר!");
                    return;
                }

                // המרת הטקסט למספר שלם והעלאת המונה
                int numberGuessed = Integer.parseInt(userText);
                attempts++;
                etGuess.setText("");

                // השוואה למספר הסודי
                if (numberGuessed > secretNumber) {
                    tvMessage.setText(getString(R.string.higherThanNeeded));
                    tvAttempts.setText(getString(R.string.attemptCounter)+" "+ attempts);
                } else if ( numberGuessed< secretNumber) {
                    tvMessage.setText(getString(R.string.lowerThanNeeded));
                    tvAttempts.setText(getString(R.string.attemptCounter)+" "+ attempts);
                } else {
                    tvAttempts.setVisibility(View.GONE);
                    tvMessage.setText("כל הכבוד! גילית את המספר הנכון ב-" + attempts + " ניסיונות! ");
                    btnGuess.setEnabled(false);
                    btnGuess.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(MainActivity.this, R.color.gray)));
                    btnPlayAgain.setVisibility(View.VISIBLE);
                }
            }
        });
        btnPlayAgain.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                startNewGame();
            }
        });

    }
    private void startNewGame() {
        secretNumber= (int)(Math.random()*100)+1;
        attempts = 0;

        etGuess.setText("");
        tvMessage.setText("הכנס מספר בין 1 ל-100 ונסה לנחש!");
        btnGuess.setEnabled(true);
        tvAttempts.setVisibility(VISIBLE);
        tvAttempts.setText(getString(R.string.attemptCounter)+" "+ attempts);
        btnGuess.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.lightBlue)));
        btnPlayAgain.setVisibility(View.GONE);
    }






}