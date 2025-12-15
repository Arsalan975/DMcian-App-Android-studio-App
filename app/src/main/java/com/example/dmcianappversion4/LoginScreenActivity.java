package com.example.dmcianappversion4;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginScreenActivity extends AppCompatActivity {

    private Button button;
    private EditText editText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_screen);

        editText = findViewById(R.id.emailtype);


        button = (Button) findViewById(R.id.loginbutton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email= editText.getText().toString();

                if (email.equals("student@dmscollege.ac.in")) {
                    startActivity(new Intent(LoginScreenActivity.this, MainActivity.class));
                    finish();
                }
                else if (email.equals("admin@dmscollege.ac.in")) {
                    startActivity(new Intent(LoginScreenActivity.this, AdminActivity.class));
                    finish();
                }
                else if (email.equals("counsellor@dmscollege.ac.in")) {
                    startActivity(new Intent(LoginScreenActivity.this, MainActivity.class));
                    finish();
                }
                else {
                    Toast.makeText(getBaseContext(), "Please Enter a correct email address", Toast.LENGTH_SHORT).show();

                }

            }
        });



    }
}