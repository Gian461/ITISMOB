package com.itismob.s02.lucas.gian.carlo.mco;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class OfficerDashboardActivity extends AppCompatActivity {

    private View layoutManage, layoutAnnouncements, rvApplicants;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_officer_dashboard);
        UiUtils.applySystemBarPadding(findViewById(R.id.root));

        findViewById(R.id.tvBack).setOnClickListener(v -> finish());

        layoutManage = findViewById(R.id.layoutManageProfile);
        layoutAnnouncements = findViewById(R.id.layoutAnnouncements);
        rvApplicants = findViewById(R.id.rvApplicants);

        RecyclerView recycler = (RecyclerView) rvApplicants;
        recycler.setLayoutManager(new LinearLayoutManager(this));

        List<Applicant> mockApplicants = new ArrayList<>();
        mockApplicants.add(new Applicant("Ken Evryt Ybanez", "BS Information Technology"));
        mockApplicants.add(new Applicant("Carlos Miguel Austria", "BS Computer Science"));
        mockApplicants.add(new Applicant("Aron Chaz Zuniga", "BS Information Systems"));

        recycler.setAdapter(new ApplicantAdapter(mockApplicants));

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            layoutManage.setVisibility(View.GONE);
            layoutAnnouncements.setVisibility(View.GONE);
            rvApplicants.setVisibility(View.GONE);

            int itemId = item.getItemId();
            if (itemId == R.id.nav_manage) {
                layoutManage.setVisibility(View.VISIBLE);
                return true;
            } else if (itemId == R.id.nav_announcements) {
                layoutAnnouncements.setVisibility(View.VISIBLE);
                return true;
            } else if (itemId == R.id.nav_applicants) {
                rvApplicants.setVisibility(View.VISIBLE);
                return true;
            }
            return false;
        });
    }

    public static class Applicant {
        String name, degree;
        public Applicant(String name, String degree) {
            this.name = name;
            this.degree = degree;
        }
    }

    public static class ApplicantAdapter extends RecyclerView.Adapter<ApplicantAdapter.ViewHolder> {
        private final List<Applicant> applicants;

        public ApplicantAdapter(List<Applicant> applicants) {
            this.applicants = applicants;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_applicant, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Applicant applicant = applicants.get(position);
            holder.tvName.setText(applicant.name);
            holder.tvDegree.setText(applicant.degree);

            holder.btnAccept.setOnClickListener(v -> {
                Toast.makeText(v.getContext(), "Accepted " + applicant.name, Toast.LENGTH_SHORT).show();
                applicants.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, applicants.size());
            });

            holder.btnReject.setOnClickListener(v -> {
                Toast.makeText(v.getContext(), "Rejected " + applicant.name, Toast.LENGTH_SHORT).show();
                applicants.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, applicants.size());
            });
        }

        @Override
        public int getItemCount() { return applicants.size(); }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvName, tvDegree;
            MaterialButton btnAccept, btnReject;

            ViewHolder(View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tvApplicantName);
                tvDegree = itemView.findViewById(R.id.tvApplicantDegree);
                btnAccept = itemView.findViewById(R.id.btnAccept);
                btnReject = itemView.findViewById(R.id.btnReject);
            }
        }
    }
}