package com.itismob.s02.lucas.gian.carlo.mco;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.LinkedHashSet;
import java.util.Set;

/** Account verification: link DLSU email, ID number, degree program and (optionally) Facebook. */
public class VerificationActivity extends AppCompatActivity {

    public static final String EXTRA_EMAIL = "extra_email";
    public static final String EXTRA_ID_NUMBER = "extra_id_number";

    private TextInputLayout tilEmail, tilIdNumber, tilDegree, tilFacebook;
    private TextInputEditText etEmail, etIdNumber, etFacebook;
    private MaterialAutoCompleteTextView actDegree;
    private ChipGroup chipInterests;
    private TextView tvFacebookStatus;
    private Button btnLinkFacebook;

    private boolean facebookLinked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verification);
        UiUtils.applySystemBarPadding(findViewById(R.id.root));

        tilEmail = findViewById(R.id.tilEmail);
        tilIdNumber = findViewById(R.id.tilIdNumber);
        tilDegree = findViewById(R.id.tilDegree);
        tilFacebook = findViewById(R.id.tilFacebook);
        etEmail = findViewById(R.id.etEmail);
        etIdNumber = findViewById(R.id.etIdNumber);
        etFacebook = findViewById(R.id.etFacebook);
        actDegree = findViewById(R.id.actDegree);
        chipInterests = findViewById(R.id.chipInterests);
        tvFacebookStatus = findViewById(R.id.tvFacebookStatus);
        btnLinkFacebook = findViewById(R.id.btnLinkFacebook);

        // Pre-fill whatever the registration screen already collected.
        Intent in = getIntent();
        if (in.getStringExtra(EXTRA_EMAIL) != null) etEmail.setText(in.getStringExtra(EXTRA_EMAIL));
        if (in.getStringExtra(EXTRA_ID_NUMBER) != null) etIdNumber.setText(in.getStringExtra(EXTRA_ID_NUMBER));

        // Degree program dropdown
        actDegree.setSimpleItems(R.array.degree_programs);

        // Interest chips (optional, used for recommendations)
        LayoutInflater inflater = LayoutInflater.from(this);
        for (String tag : OrgData.TAGS) {
            Chip chip = (Chip) inflater.inflate(R.layout.chip_filter, chipInterests, false);
            chip.setId(View.generateViewId());
            chip.setTag(tag);
            chip.setText(tag);
            chipInterests.addView(chip);
        }

        btnLinkFacebook.setOnClickListener(v -> toggleFacebookLink());
        findViewById(R.id.btnVerify).setOnClickListener(v -> attemptVerify());
    }

    private void toggleFacebookLink() {
        tilFacebook.setError(null);
        if (facebookLinked) {            // unlink
            facebookLinked = false;
            etFacebook.setEnabled(true);
            updateFacebookUi();
            return;
        }
        String account = getText(etFacebook);
        if (TextUtils.isEmpty(account)) {
            tilFacebook.setError(getString(R.string.err_facebook));
            return;
        }
        // TODO: replace with the real Facebook Login SDK flow.
        facebookLinked = true;
        etFacebook.setEnabled(false);
        updateFacebookUi();
    }

    private void updateFacebookUi() {
        if (facebookLinked) {
            tvFacebookStatus.setText(getString(R.string.facebook_linked, getText(etFacebook)));
            tvFacebookStatus.setTextColor(getColor(R.color.dlsu_green));
            btnLinkFacebook.setText(R.string.unlink_facebook);
        } else {
            tvFacebookStatus.setText(R.string.facebook_not_linked);
            tvFacebookStatus.setTextColor(getColor(R.color.text_secondary));
            btnLinkFacebook.setText(R.string.link_facebook);
        }
    }

    private void attemptVerify() {
        tilEmail.setError(null);
        tilIdNumber.setError(null);
        tilDegree.setError(null);

        String email = getText(etEmail).toLowerCase();
        String idNumber = getText(etIdNumber);
        String degree = actDegree.getText() == null ? "" : actDegree.getText().toString().trim();
        boolean valid = true;

        if (TextUtils.isEmpty(email)) {
            tilEmail.setError(getString(R.string.err_required));
            valid = false;
        } else if (!email.endsWith("@dlsu.edu.ph")) {
            tilEmail.setError(getString(R.string.err_email));
            valid = false;
        }

        if (!idNumber.matches("\\d{8}")) {
            tilIdNumber.setError(getString(R.string.err_id));
            valid = false;
        }

        if (TextUtils.isEmpty(degree)) {
            tilDegree.setError(getString(R.string.err_degree));
            valid = false;
        }

        if (!valid) return;

        Set<String> interests = new LinkedHashSet<>();
        for (int i = 0; i < chipInterests.getChildCount(); i++) {
            Chip chip = (Chip) chipInterests.getChildAt(i);
            if (chip.isChecked()) interests.add((String) chip.getTag());
        }

        // Prototype only: keep everything in memory.
        UserSession.email = email;
        UserSession.idNumber = idNumber;
        UserSession.degreeProgram = degree;
        UserSession.interests = interests;
        UserSession.facebookLinked = facebookLinked;
        UserSession.facebookAccount = facebookLinked ? getText(etFacebook) : "";

        Toast.makeText(this, R.string.account_verified, Toast.LENGTH_SHORT).show();

        Intent next = new Intent(this, OrganizationDirectoryActivity.class);
        next.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(next);
    }

    private String getText(TextInputEditText et) {
        return et.getText() == null ? "" : et.getText().toString().trim();
    }
}
