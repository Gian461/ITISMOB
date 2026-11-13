package com.itismob.s02.lucas.gian.carlo.mco;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** Registration screen. */
public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilFullName, tilIdNumber, tilEmail, tilAge, tilPassword, tilConfirmPassword;
    private TextInputEditText etFullName, etIdNumber, etEmail, etAge, etPassword, etConfirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        tilFullName = findViewById(R.id.tilFullName);
        tilIdNumber = findViewById(R.id.tilIdNumber);
        tilEmail = findViewById(R.id.tilEmail);
        tilAge = findViewById(R.id.tilAge);
        tilPassword = findViewById(R.id.tilPassword);
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword);

        etFullName = findViewById(R.id.etFullName);
        etIdNumber = findViewById(R.id.etIdNumber);
        etEmail = findViewById(R.id.etEmail);
        etAge = findViewById(R.id.etAge);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        Button btnCreate = findViewById(R.id.btnCreateAccount);
        TextView tvBack = findViewById(R.id.tvBackToLogin);

        btnCreate.setOnClickListener(v -> attemptRegister());
        tvBack.setOnClickListener(v -> finish()); // back to the login screen
    }

    private void attemptRegister() {
        clearErrors();

        String fullName = getText(etFullName);
        String idNumber = getText(etIdNumber);
        String email = getText(etEmail).toLowerCase();
        String ageStr = getText(etAge);
        String password = getText(etPassword);
        String confirm = getText(etConfirmPassword);
        boolean valid = true;

        if (TextUtils.isEmpty(fullName)) {
            tilFullName.setError(getString(R.string.err_required));
            valid = false;
        }

        if (!idNumber.matches("\\d{8}")) {
            tilIdNumber.setError(getString(R.string.err_id));
            valid = false;
        }

        if (TextUtils.isEmpty(email)) {
            tilEmail.setError(getString(R.string.err_required));
            valid = false;
        } else if (!email.endsWith("@dlsu.edu.ph")) {
            tilEmail.setError(getString(R.string.err_email));
            valid = false;
        }

        int age = -1;
        try {
            age = Integer.parseInt(ageStr);
        } catch (NumberFormatException ignored) { }
        if (age < 16 || age > 99) {
            tilAge.setError(getString(R.string.err_age));
            valid = false;
        }

        if (password.length() < 8) {
            tilPassword.setError(getString(R.string.err_password));
            valid = false;
        }

        if (!password.equals(confirm)) {
            tilConfirmPassword.setError(getString(R.string.err_password_match));
            valid = false;
        }

        if (!valid) return;

        // TODO: save the account to your backend (e.g. Firebase Auth + Firestore).
        Toast.makeText(this, "Account created (placeholder)", Toast.LENGTH_SHORT).show();

        // Next step: account verification (screen 3).
        Intent next = new Intent(this, VerificationActivity.class);
        next.putExtra(VerificationActivity.EXTRA_EMAIL, email);
        next.putExtra(VerificationActivity.EXTRA_ID_NUMBER, idNumber);
        startActivity(next);
        finish();
    }

    private void clearErrors() {
        tilFullName.setError(null);
        tilIdNumber.setError(null);
        tilEmail.setError(null);
        tilAge.setError(null);
        tilPassword.setError(null);
        tilConfirmPassword.setError(null);
    }

    private String getText(TextInputEditText et) {
        return et.getText() == null ? "" : et.getText().toString().trim();
    }
}
