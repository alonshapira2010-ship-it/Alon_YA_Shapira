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

public class MainActivity extends AppCompatActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, SeekBar.OnSeekBarChangeListener {

    private Button btnSendMessage;
    private Button btnFollow;
    private Switch swSwitch;

    private SeekBar sbSeekBar;
    private ImageView imgFalafel;
    private ImageView imgHaifa;

    private int secretNumber;
    private int attempts = 0;
    private EditText etGuess;
    private Button btnGuess;
    private TextView tvMessage;
    private Button btnPlayAgain;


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
        btnSendMessage=findViewById(R.id.btnSendMessage);
        btnFollow= findViewById(R.id.btnFollow);
        btnSendMessage.setOnClickListener(this);
        btnFollow.setOnClickListener(this);

        swSwitch= findViewById(R.id.swSwitch);
        swSwitch.setOnCheckedChangeListener(this);

        sbSeekBar = findViewById(R.id.sbSeekBar);
        imgFalafel = findViewById(R.id.imgFalafel);
        imgHaifa = findViewById(R.id.imgHaifa);

        sbSeekBar.setOnSeekBarChangeListener(this);
        float initialProgress = (float) sbSeekBar.getProgress() / sbSeekBar.getMax();
        imgFalafel.setAlpha(initialProgress);       // תמונה ראשונה מקבלת את הערך ההתחלתי
        imgHaifa.setAlpha(1.0f - initialProgress);

        etGuess = findViewById(R.id.etGuess);
        btnGuess = findViewById(R.id.btnGuess);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        tvMessage = findViewById(R.id.tvMessage);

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

                // השוואה למספר הסודי
                if (numberGuessed > secretNumber) {
                    tvMessage.setText("המספר גדול מדי, נסה מספר קטן יותר ");
                } else if ( numberGuessed< secretNumber) {
                    tvMessage.setText("המספר קטן מדי, נסה מספר גדול יותר ️");
                } else {
                    // ניצחון!
                    tvMessage.setText("כל הכבוד! גילית את המספר ב-" + attempts + " ניסיונות! ");
                    btnGuess.setEnabled(false);           // השבתת כפתור הניחוש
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
        btnPlayAgain.setVisibility(View.GONE);
    }

    @Override
    public void onClick(View v) {
        int viewId= v.getId();
        if(viewId==R.id.btnSendMessage)
            Toast.makeText(this, R.string.opening_chat, Toast.LENGTH_LONG).show();
        else if (viewId==R.id.btnFollow) {
            Toast.makeText(this, R.string.started_following, Toast.LENGTH_SHORT).show();
            btnFollow.setText(R.string.following);
        }
    }

    @Override
    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {

        if (b) {
            Toast.makeText(this, "ON", Toast.LENGTH_SHORT).show();
            btnFollow.setVisibility(VISIBLE);
            btnSendMessage.setVisibility(VISIBLE);
        }
        else {
            Toast.makeText(this, "OFF", Toast.LENGTH_SHORT).show();
            btnFollow.setVisibility(INVISIBLE);
            btnSendMessage.setVisibility(INVISIBLE);

        }
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        float alpha = (float) progress / seekBar.getMax();

        imgFalafel.setAlpha(alpha);

        imgHaifa.setAlpha(1.0f - alpha);
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }
}