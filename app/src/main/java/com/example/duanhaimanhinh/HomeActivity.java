package com.example.duanhaimanhinh;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    TextView txtName, txtStudentId, txtBirth, txtMajor, txtAddress;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        // Ánh xạ view
        txtName = findViewById(R.id.txtName);
        txtStudentId = findViewById(R.id.txtStudentId);
        txtBirth = findViewById(R.id.txtBirth);
        txtMajor = findViewById(R.id.txtMajor);
        txtAddress = findViewById(R.id.txtAddress);
        btnLogout = findViewById(R.id.btnLogout);

        // Gán thông tin sinh viên
        txtName.setText("Họ và tên: Trần Hồng Việt");
        txtStudentId.setText("Mã sinh viên: 23115053122345");
        txtBirth.setText("Ngày sinh: 06/08/2005");
        txtMajor.setText("Ngành học: Công nghệ thông tin");
        txtAddress.setText("Quê quán: Khánh Hòa");

        // Xử lý nút đăng xuất
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
