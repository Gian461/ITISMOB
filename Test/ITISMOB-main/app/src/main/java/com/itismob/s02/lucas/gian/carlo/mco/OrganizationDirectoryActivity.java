package com.itismob.s02.lucas.gian.carlo.mco;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Organization directory: search by name, filter by tag, and see recommended orgs. */
public class OrganizationDirectoryActivity extends AppCompatActivity
        implements FilterBottomSheet.Listener {

    private static final String STATE_TAGS = "state_selected_tags";

    private TextInputEditText etSearch;
    private MaterialButton btnFilter;
    private View layoutRecommended;
    private TextView tvAllTitle, tvEmpty;
    private RecyclerView rvOrganizations;

    private OrganizationAdapter listAdapter;
    private final Set<String> selectedTags = new LinkedHashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_directory);
        UiUtils.applySystemBarPadding(findViewById(R.id.root));

        if (savedInstanceState != null) {
            ArrayList<String> saved = savedInstanceState.getStringArrayList(STATE_TAGS);
            if (saved != null) selectedTags.addAll(saved);
        }

        etSearch = findViewById(R.id.etSearch);
        btnFilter = findViewById(R.id.btnFilter);
        layoutRecommended = findViewById(R.id.layoutRecommended);
        tvAllTitle = findViewById(R.id.tvAllTitle);
        tvEmpty = findViewById(R.id.tvEmpty);
        rvOrganizations = findViewById(R.id.rvOrganizations);
        RecyclerView rvRecommended = findViewById(R.id.rvRecommended);

        // Recommended (horizontal cards)
        OrganizationAdapter recAdapter = new OrganizationAdapter(true, this::openOrganization);
        rvRecommended.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvRecommended.setAdapter(recAdapter);
        List<Organization> recommended = OrgData.getRecommended();
        recAdapter.setItems(recommended);
        findViewById(R.id.layoutRecommended).setTag(recommended.isEmpty() ? "empty" : "has");

        // Full directory (vertical list)
        listAdapter = new OrganizationAdapter(false, this::openOrganization);
        rvOrganizations.setLayoutManager(new LinearLayoutManager(this));
        rvOrganizations.setAdapter(listAdapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) { }
            @Override public void onTextChanged(CharSequence s, int st, int b, int c) { }
            @Override public void afterTextChanged(Editable s) { refresh(); }
        });

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, UserProfileActivity.class))
        );

        findViewById(R.id.btnNotifications).setOnClickListener(v ->
                startActivity(new Intent(this, NotificationsActivity.class))
        );

        findViewById(R.id.btnOfficerDash).setOnClickListener(v ->
                startActivity(new Intent(this, OfficerDashboardActivity.class))
        );

        btnFilter.setOnClickListener(v ->
                FilterBottomSheet.newInstance(selectedTags)
                        .show(getSupportFragmentManager(), "filter"));

        refresh();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putStringArrayList(STATE_TAGS, new ArrayList<>(selectedTags));
    }

    @Override
    public void onFiltersApplied(Set<String> tags) {
        selectedTags.clear();
        selectedTags.addAll(tags);
        refresh();
    }

    private void refresh() {
        String query = etSearch.getText() == null ? "" : etSearch.getText().toString();
        List<Organization> results = OrgData.search(query, selectedTags);
        listAdapter.setItems(results);

        boolean searching = !query.trim().isEmpty() || !selectedTags.isEmpty();

        // Recommended section only makes sense on the unfiltered directory.
        boolean hasRecommended = "has".equals(layoutRecommended.getTag());
        layoutRecommended.setVisibility(!searching && hasRecommended ? View.VISIBLE : View.GONE);

        tvAllTitle.setText(searching
                ? getResources().getQuantityString(R.plurals.results_count, results.size(), results.size())
                : getString(R.string.all_organizations));

        tvEmpty.setVisibility(results.isEmpty() ? View.VISIBLE : View.GONE);
        rvOrganizations.setVisibility(results.isEmpty() ? View.GONE : View.VISIBLE);

        btnFilter.setText(selectedTags.isEmpty()
                ? getString(R.string.filter)
                : getString(R.string.filter_with_count, selectedTags.size()));
    }

    private void openOrganization(Organization org) {
        Intent intent = new Intent(this, OrganizationDetailsActivity.class);
        intent.putExtra(OrganizationDetailsActivity.EXTRA_ORG_ID, org.getId());
        startActivity(intent);
    }
}
