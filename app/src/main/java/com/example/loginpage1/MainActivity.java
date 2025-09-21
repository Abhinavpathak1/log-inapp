package com.example.loginpage1;

import static android.app.ProgressDialog.show;

import android.content.Intent;
import android.os.Bundle;
import android.renderscript.Sampler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EditText editText1,editTextTextPassword;
        Button signup,button2,google;
        FirebaseAuth auth;
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        editText1 = findViewById(R.id.editText1);
        auth = FirebaseAuth.getInstance();

        editTextTextPassword = findViewById(R.id.editTextTextPassword);
        signup= findViewById(R.id.signup);
        google = findViewById(R.id.google);

        button2 = findViewById(R.id.button2);
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this,MainActivity3.class);
                startActivity(i);

            }
        });
        google.setOnClickListener(view -> {
            auth.signInAnonymously()
                    .addOnCompleteListener(MainActivity.this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                FirebaseUser user = auth.getCurrentUser();
                                Toast.makeText(MainActivity.this, "Logged in as: " + user.getUid(), Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(MainActivity.this, "Login failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String value = editText1.getText().toString();
                String value2 = editTextTextPassword.getText().toString();
                if(value.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please Enter the user di or phone no. or email", Toast.LENGTH_SHORT).show();

                }
                else if (value2.isEmpty()) {
                    Toast.makeText(getApplicationContext(),"please enter the Password",Toast.LENGTH_SHORT).show();

                }
                else{
                    auth.signInWithEmailAndPassword(value, value2)
                            .addOnCompleteListener(task -> {
                                if (task.isSuccessful()) {
                                    FirebaseUser user = auth.getCurrentUser();
                                    if (user != null && user.isEmailVerified()) {
                                        Toast.makeText(getApplicationContext(), "login successfully", Toast.LENGTH_SHORT).show();
                                        Intent i = new Intent(MainActivity.this,MainActivity.class);
                                        startActivity(i);
                                    }
                                } else {
                                    Toast.makeText(getApplicationContext(), "user di/passward is wrong", Toast.LENGTH_SHORT).show();
                                }
                            });

                }

            }

        });


    }
};