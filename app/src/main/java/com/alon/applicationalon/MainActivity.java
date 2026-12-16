package com.alon.applicationalon;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "RinatMainActivity";
    Button btnPlus, btnMinus, btnCheck, btnNewGame, btnPlus10, btnMinus10;
    TextView tvNumber, tvMessage, tvCounter;
    ImageView imgTrophy;
    EditText etMinimum, etMaximum;

    // Game variables
    int counter, randomNumber;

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

        initViews();

        initListeners();
        btnPlus.setEnabled(false);
        btnMinus.setEnabled(false);
        btnPlus10.setEnabled(false);
        btnMinus10.setEnabled(false);
        btnCheck.setEnabled(false);




    }

    private void newGame() {
        counter = 0;
        String etMin= etMinimum.getText().toString();
        String etMax= etMaximum.getText().toString();
        int minNumber = Integer.parseInt(etMin);
        int maxNumber = Integer.parseInt(etMax);
        etMinimum.setEnabled(false);
        etMaximum.setEnabled(false);



        randomNumber = (int)(Math.random() * ((maxNumber - minNumber) + 1)) + minNumber;
        tvNumber.setText((minNumber+maxNumber)/2 +"");
        tvCounter.setText("מספר ניסיונות: " + counter);
        tvMessage.setText("האם תצליח לנחש?");

        tvMessage.setTextColor(ContextCompat.getColor(this, R.color.defaultColor));

        Log.d(TAG,randomNumber+"");

        imgTrophy.setVisibility(View.GONE);
        btnPlus.setEnabled(true);
        btnMinus.setEnabled(true);
        btnCheck.setEnabled(true);
        btnPlus10.setEnabled(true);
        btnMinus10.setEnabled(true);
    }

    private void initViews() {
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);
        btnPlus10= findViewById(R.id.btnPlus10);
        btnMinus10= findViewById(R.id.btnMinus10);

        tvNumber = findViewById(R.id.tvNumber);
        tvMessage = findViewById(R.id.tvMessage);
        tvCounter = findViewById(R.id.tvCounter);

        imgTrophy=findViewById(R.id.imgTrophy);

        etMinimum = findViewById(R.id.etMinimum);
        etMaximum = findViewById(R.id.etMaximum);
    }

    private void initListeners() {
        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לעלות מעל 100

                    currentIntNumber++;
                    tvNumber.setText(String.format("%d", currentIntNumber));

            }
        });
        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לרדת מתחת ל 1

                    currentIntNumber--;
                    tvNumber.setText(String.format("%d", currentIntNumber));

            }
        });
        btnPlus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);

                    currentIntNumber+=10;
                    tvNumber.setText(String.format("%d", currentIntNumber));

            }
        });
        btnMinus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);

                    currentIntNumber-=10;
                    tvNumber.setText(String.format("%d", currentIntNumber));

            }
        });
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                counter++;
                tvCounter.setText("מספר ניסיונות: " + counter);
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                if (currentIntNumber < randomNumber) {
                    if (Math.abs(randomNumber-currentIntNumber)>20)
                        tvMessage.setText("המספר קטן מדי! "+ getString(R.string.frozen));
                    else if (Math.abs(randomNumber-currentIntNumber)>10)
                        tvMessage.setText("המספר קטן מדי! "+ getString(R.string.cold));
                    else if (Math.abs(randomNumber-currentIntNumber)>5)
                        tvMessage.setText("המספר קטן מדי! "+ getString(R.string.hot));
                    else
                        tvMessage.setText("המספר קטן מדי! "+ getString(R.string.boiling));


                    tvMessage.setTextColor(ContextCompat.getColor(MainActivity.this, R.color.red));
                    if (counter==10) {
                        tvMessage.setText("הפסדת, השתמשת ב10 הניסיונות שלך. המספר שהוגרל הוא: " + randomNumber);
                        btnPlus.setEnabled(false);
                        btnMinus.setEnabled(false);
                        btnCheck.setEnabled(false);
                        btnPlus10.setEnabled(false);
                        btnMinus10.setEnabled(false);
                        etMinimum.setEnabled(true);
                        etMaximum.setEnabled(true);
                        etMinimum.setText("");
                        etMaximum.setText("");
                        etMinimum.setEnabled(true);
                        etMaximum.setEnabled(true);
                    }
                }
                else if (currentIntNumber > randomNumber) {
                    if (Math.abs(randomNumber-currentIntNumber)>20)
                        tvMessage.setText("המספר גדול מדי! "+ getString(R.string.frozen));
                    else if (Math.abs(randomNumber-currentIntNumber)>10)
                        tvMessage.setText("המספר גדול מדי! "+ getString(R.string.cold));
                    else if (Math.abs(randomNumber-currentIntNumber)>5)
                        tvMessage.setText("המספר גדול מדי! "+ getString(R.string.hot));
                    else
                        tvMessage.setText("המספר גדול מדי! "+ getString(R.string.boiling));

                    tvMessage.setTextColor(ContextCompat.getColor(MainActivity.this, R.color.red));
                    if (counter==10) {
                        tvMessage.setText("הפסדת, השתמשת ב10 הניסיונות שלך. המספר שהוגרל הוא: " + randomNumber);
                        btnPlus.setEnabled(false);
                        btnMinus.setEnabled(false);
                        btnCheck.setEnabled(false);
                        btnPlus10.setEnabled(false);
                        btnMinus10.setEnabled(false);
                        etMinimum.setText("");
                        etMaximum.setText("");
                        etMinimum.setEnabled(true);
                        etMaximum.setEnabled(true);
                    }
                }
                else {
                    tvMessage.setText("כל הכבוד! הצלחת!");
                    tvMessage.setTextColor(ContextCompat.getColor(MainActivity.this, R.color.green));
                    imgTrophy.setVisibility(View.VISIBLE);

                    btnPlus.setEnabled(false);
                    btnMinus.setEnabled(false);
                    btnCheck.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                    etMinimum.setText("");
                    etMaximum.setText("");
                    etMinimum.setEnabled(true);
                    etMaximum.setEnabled(true);
                }
            }
        });
        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (!etMinimum.getText().toString().trim().isEmpty() && !etMaximum.getText().toString().trim().isEmpty())
                    newGame();
                else
                    tvMessage.setText("כדי להתחיל את המשחק אתה חייב לבחור שני מספרים: אחד מינימלי והשני מקסימלי");
            }
        });

    }
}