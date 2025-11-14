package com.thanhnguyen.baitap2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    private ImageView btnNextSignUp;
    private TextView tvRecovery;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup); // layout signup bạn đã làm

        // Ánh xạ
        btnNextSignUp = findViewById(R.id.btnNextSignUp);
        tvRecovery = findViewById(R.id.tvRecovery);

        // Nút tròn xanh (create account)
        btnNextSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // TODO: xử lý tạo tài khoản thật ở đây
                Toast.makeText(SignUpActivity.this, "Sign up clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Text Recovery (tạm thời toast, sau này mở màn forgot password)
        tvRecovery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(SignUpActivity.this, "Recovery clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
