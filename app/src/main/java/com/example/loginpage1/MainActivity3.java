package com.example.loginpage1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.FragmentManager;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity3 extends AppCompatActivity {
    Button tvLogin,btnSignUp,otpBtn,otpBtn1;
    EditText etConfirmPassword,etPassword,etEmail,phone,Area,etName;
    FirebaseAuth auth;
    FirebaseDatabase fdb;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        fdb= FirebaseDatabase.getInstance();

        db = new DatabaseHelper(this);
        auth = FirebaseAuth.getInstance();
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etPassword = findViewById(R.id.etPassword);
        etEmail = findViewById(R.id.etEmail);
        phone = findViewById(R.id.phone);
        etName = findViewById(R.id.etName);
        Area= findViewById(R.id.Area);
        tvLogin = findViewById(R.id.tvLogin);
        btnSignUp = findViewById(R.id.btnSignUp);
        otpBtn = findViewById(R.id.otpBtn);
        otpBtn1 = findViewById(R.id.otpBtn1);
        
        otpBtn.setOnClickListener(v-> {
            verificationDalogfragment  dialog = verificationDalogfragment.newInstance("phone", phone);
            dialog.show(getSupportFragmentManager(),"verifydialog");
        });
        otpBtn1.setOnClickListener(v-> {
            verificationDalogfragment dialog = verficationdialogemail.newInstance("email", etEmail);
            dialog.show(getSupportFragmentManager(),"verifydialog");
        });
        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = etEmail.getText().toString();
                String password = etPassword.getText().toString();
                String confirmPassword = etConfirmPassword.getText().toString();
                String name = etName.getText().toString();
                String area = Area.getText().toString();
                String phoneNo = phone.getText().toString();
                if (password.equals(confirmPassword)) {
                    auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            if (auth.getCurrentUser() != null) {
                                String userId = auth.getCurrentUser().getUid();
                                com.google.firebase.database.DatabaseReference userRef = FirebaseDatabase.getInstance().getReference("users").child(userId);

                                userRef.child("name").setValue(name);
                                userRef.child("email").setValue(email);
                                userRef.child("password").setValue(password);
                                userRef.child("phone").setValue(phoneNo);
                                userRef.child("area").setValue(area);
                                Toast.makeText(MainActivity3.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                                Intent i = new Intent(MainActivity3.this,MainActivity.class);
                                startActivity(i);
                            }
                        }
                    });
                }

            }});


        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity3.this,MainActivity.class);
                startActivity(i);
            }
        });

    }
}