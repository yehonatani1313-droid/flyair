package com.example.flyair;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText usernameField = findViewById(R.id.usernameField);
        EditText passwordField = findViewById(R.id.passwordField);
        Button loginBtn = findViewById(R.id.loginBtn);
        Button forgotBtn = findViewById(R.id.forgotPasswordBtn);
        Button newUserBtn = findViewById(R.id.newUserBtn);

        loginBtn.setOnClickListener(v -> {
            String username = usernameField.getText().toString();
            String password = passwordField.getText().toString();

            // כאן אפשר להוסיף בדיקה מול מסד נתונים
            if(username.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "אנא מלא את כל השדות", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "ניסית להתחבר עם: " + username, Toast.LENGTH_SHORT).show();
            }
        });

        forgotBtn.setOnClickListener(v -> Toast.makeText(this, "שכחתי סיסמה נלחץ", Toast.LENGTH_SHORT).show());

        newUserBtn.setOnClickListener(v -> Toast.makeText(this, "משתמש חדש נלחץ", Toast.LENGTH_SHORT).show());
    }
}
