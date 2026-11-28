package com.alon.applicationalon;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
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