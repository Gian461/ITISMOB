package com.itismob.s02.lucas.gian.carlo.mco;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

/** Organization details screen. */
public class OrganizationDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_ORG_ID = "extra_org_id";

    private TextView tvBack, tvLogo, tvOrgName, tvDescription;
    private ChipGroup chipTags;
    private MaterialButton btnApply;
    private Organization organization;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_organization_details);
        UiUtils.applySystemBarPadding(findViewById(R.id.root));

        // Find the org that was tapped in the directory
        int orgId = getIntent().getIntExtra(EXTRA_ORG_ID, -1);
        for (Organization org : OrgData.getAll()) {
            if (org.getId() == orgId) {
                this.organization = org;
            }
        }
        if (this.organization == null) {
            finish();
            return;
        }

        this.tvBack = findViewById(R.id.tvBack);
        this.tvLogo = findViewById(R.id.tvLogo);
        this.tvOrgName = findViewById(R.id.tvOrgName);
        this.tvDescription = findViewById(R.id.tvDescription);
        this.chipTags = findViewById(R.id.chipTags);
        this.btnApply = findViewById(R.id.btnApply);

        this.tvBack.setOnClickListener(v -> finish()); // back to the directory

        // Logo, name and tags
        this.tvLogo.setText(this.organization.getInitials());
        this.tvLogo.getBackground().mutate().setTint(this.organization.getColor());
        this.tvOrgName.setText(this.organization.getName());

        LayoutInflater inflater = LayoutInflater.from(this);
        for (String tag : this.organization.getTags()) {
            Chip chip = (Chip) inflater.inflate(R.layout.chip_tag, this.chipTags, false);
            chip.setText(tag);
            this.chipTags.addView(chip);
        }

        // TODO: load the full description, requirements, contact info and officers from your backend.
        // Prototype: only the summary is real, the rest is sample text from strings.xml.
        this.tvDescription.setText(this.organization.getSummary());

        this.btnApply.setOnClickListener(v -> {
            // TODO: save the application to your backend (e.g. Firestore) and require a verified account.
            Toast.makeText(this, getString(R.string.apply_soon, this.organization.getName()),
                    Toast.LENGTH_SHORT).show();
        });
    }
}
