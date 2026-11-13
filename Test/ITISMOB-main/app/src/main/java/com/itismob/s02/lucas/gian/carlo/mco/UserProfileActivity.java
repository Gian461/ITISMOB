package com.itismob.s02.lucas.gian.carlo.mco;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class UserProfileActivity extends AppCompatActivity {

    private TextInputLayout tilDegree, tilCollege;
    private MaterialAutoCompleteTextView actDegree, actCollege;
    private TextInputEditText etBio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);
        UiUtils.applySystemBarPadding(findViewById(R.id.root));

        this.tilDegree = findViewById(R.id.tilDegree);
        this.tilCollege = findViewById(R.id.tilCollege);
        this.actDegree = findViewById(R.id.actDegree);
        this.actCollege = findViewById(R.id.actCollege);
        this.etBio = findViewById(R.id.etBio);

        TextView tvBack = findViewById(R.id.tvBack);
        MaterialButton btnChangePhoto = findViewById(R.id.btnChangePhoto);
        MaterialButton btnSave = findViewById(R.id.btnSaveProfile);

        tvBack.setOnClickListener(v -> finish());

        this.actDegree.setSimpleItems(R.array.degree_programs);
        this.actDegree.setText(UserSession.degreeProgram, false);
        this.actCollege.setSimpleItems(R.array.colleges);

        btnChangePhoto.setOnClickListener(v ->
                Toast.makeText(this, R.string.photo_soon, Toast.LENGTH_SHORT).show());
        btnSave.setOnClickListener(v -> attemptSave());

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            UserSession.reset();
            Intent login = new Intent(this, MainActivity.class);
            login.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(login);
            finish();
        });
    }

    private void attemptSave() {
        this.tilDegree.setError(null);
        this.tilCollege.setError(null);

        String degree = getText(this.actDegree);
        String college = getText(this.actCollege);
        boolean valid = true;

        if (TextUtils.isEmpty(degree)) {
            this.tilDegree.setError(getString(R.string.err_degree));
            valid = false;
        }

        if (TextUtils.isEmpty(college)) {
            this.tilCollege.setError(getString(R.string.err_college));
            valid = false;
        }

        if (!valid) return;

        UserSession.degreeProgram = degree;
        Toast.makeText(this, R.string.profile_saved, Toast.LENGTH_SHORT).show();
    }

    private String getText(TextView tv) {
        return tv.getText() == null ? "" : tv.getText().toString().trim();
    }
}