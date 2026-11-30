package com.example.beershevachesshub;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etFullName, etUsername, etRegEmail, etRegPassword, etConfirmPassword;
    private Button btnCreateAccount;
    private TextView tvGoToLogin;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        if (FirebaseApp.getApps(this).isEmpty()) {
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setApplicationId("1:755090911682:android:4b1de875f6e91f7d8e665b")
                    .setApiKey("AIzaSyBA_5-3NZSsvgd0dV8vG9OATc9B3utbu00")
                    .setProjectId("beershevachesshub")
                    .setStorageBucket("beershevachesshub.firebasestorage.app")
                    .build();
            FirebaseApp.initializeApp(this, options);
        }

        mAuth = FirebaseAuth.getInstance();

        etFullName = findViewById(R.id.etFullName);
        etUsername = findViewById(R.id.etUsername);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);

        btnCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerNewUser();
            }
        });

        tvGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void registerNewUser() {
        String fullName = etFullName.getText().toString().trim();
        String username = etUsername.getText().toString().trim();
        String email = etRegEmail.getText().toString().trim();
        String password = etRegPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(fullName)) {
            etFullName.setError("נא להזין שם מלא");
            etFullName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(username)) {
            etUsername.setError("נא להזין שם משתמש");
            etUsername.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(email)) {
            etRegEmail.setError("נא להזין אימייל");
            etRegEmail.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(password)) {
            etRegPassword.setError("נא להזין סיסמה");
            etRegPassword.requestFocus();
            return;
        }
        if (password.length() < 6) {
            etRegPassword.setError("הסיסמה חייבת להכיל לפחות 6 תווים");
            etRegPassword.requestFocus();
            return;
        }
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("הסיסמאות אינן תואמות");
            etConfirmPassword.requestFocus();
            return;
        }

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            FirebaseUser currentUser = mAuth.getCurrentUser();
                            if (currentUser == null) {
                                Toast.makeText(RegisterActivity.this, "שגיאה באחזור מזהה משתמש", Toast.LENGTH_LONG).show();
                                return;
                            }

                            String userId = currentUser.getUid();
                            UserProfile userProfile = new UserProfile(fullName, username, email);

                            FirebaseDatabase.getInstance().getReference("Users")
                                    .child(userId)
                                    .setValue(userProfile)
                                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> dbTask) {
                                            if (dbTask.isSuccessful()) {
                                                Toast.makeText(RegisterActivity.this, "ההרשמה בוצעה בהצלחה!", Toast.LENGTH_SHORT).show();
                                                finish();
                                            } else {
                                                String dbError = (dbTask.getException() != null)
                                                        ? dbTask.getException().getMessage()
                                                        : "שגיאה לא ידועה";
                                                Toast.makeText(RegisterActivity.this, "שגיאה בשמירת הנתונים: " + dbError, Toast.LENGTH_LONG).show();
                                            }
                                        }
                                    });

                        } else {
                            String authError = (task.getException() != null)
                                    ? task.getException().getMessage()
                                    : "שגיאה לא ידועה";
                            Toast.makeText(RegisterActivity.this, "שגיאה בהרשמה: " + authError, Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
}