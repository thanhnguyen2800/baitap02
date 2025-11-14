package com.thanhnguyen.baitap2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private ImageView btnNext;
    private TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // layout login bạn đã làm

        // Ánh xạ view
        btnNext = findViewById(R.id.btnNext);
        tvRegister = findViewById(R.id.tvRegister);

        // Nút tròn cam (login)
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // TODO: sau này bạn xử lý login thật ở đây
                Toast.makeText(LoginActivity.this, "Login clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Text "Register" → mở SignUpActivity
        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });
    }
}
