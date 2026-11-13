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

/** Login screen. */
public class MainActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnFacebook = findViewById(R.id.btnFacebook);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvForgot = findViewById(R.id.tvForgotPassword);

        btnLogin.setOnClickListener(v -> attemptLogin());

        btnFacebook.setOnClickListener(v -> {
            // TODO: integrate the Facebook Login SDK
            Toast.makeText(this, "Facebook login coming soon", Toast.LENGTH_SHORT).show();
        });

        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));

        tvForgot.setOnClickListener(v -> {
            // TODO: open a ForgotPasswordActivity / send a reset email
            Toast.makeText(this, "Forgot password coming soon", Toast.LENGTH_SHORT).show();
        });
    }

    private void attemptLogin() {
        tilEmail.setError(null);
        tilPassword.setError(null);

        String email = getText(etEmail).toLowerCase();
        String password = getText(etPassword);
        boolean valid = true;

        if (TextUtils.isEmpty(email)) {
            tilEmail.setError(getString(R.string.err_required));
            valid = false;
        } else if (!email.endsWith("@dlsu.edu.ph")) {
            tilEmail.setError(getString(R.string.err_email));
            valid = false;
        }

        if (TextUtils.isEmpty(password)) {
            tilPassword.setError(getString(R.string.err_required));
            valid = false;
        }

        if (!valid) return;

        // TODO: authenticate against your backend (e.g. Firebase Auth).
        // Prototype: any valid-looking DLSU email + password goes straight to the directory.
        Intent next = new Intent(this, OrganizationDirectoryActivity.class);
        next.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(next);
    }

    private String getText(TextInputEditText et) {
        return et.getText() == null ? "" : et.getText().toString().trim();
    }
}
