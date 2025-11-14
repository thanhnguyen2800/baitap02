package com.thanhnguyen.baitap2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class IntroActivity extends AppCompatActivity {

    private ConstraintLayout startBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        // Ánh xạ
        startBtn = findViewById(R.id.startBtn);

        // Sự kiện bấm nút "Bắt đầu"
        startBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(IntroActivity.this, LoginActivity.class);
                startActivity(intent);

                // Nếu không muốn quay lại intro khi bấm back:
                // finish();
            }
        });
    }
}
