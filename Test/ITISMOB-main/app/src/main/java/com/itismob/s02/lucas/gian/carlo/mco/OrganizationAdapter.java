package com.itismob.s02.lucas.gian.carlo.mco;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

/**
 * Shows organizations either as full-width list rows (compact = false)
 * or as small horizontal "recommended" cards (compact = true).
 */
public class OrganizationAdapter extends RecyclerView.Adapter<OrganizationAdapter.ViewHolder> {

    public interface OnOrgClickListener {
        void onOrgClick(Organization org);
    }

    private static final int MAX_TAGS_COMPACT = 2;

    private final boolean compact;
    private final OnOrgClickListener listener;
    private final List<Organization> items = new ArrayList<>();

    public OrganizationAdapter(boolean compact, OnOrgClickListener listener) {
        this.compact = compact;
        this.listener = listener;
    }

    public void setItems(List<Organization> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layout = compact ? R.layout.item_org_recommended : R.layout.item_organization;
        View v = LayoutInflater.from(parent.getContext()).inflate(layout, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Organization org = items.get(position);

        h.tvLogo.setText(org.getInitials());
        h.tvLogo.getBackground().mutate().setTint(org.getColor());
        h.tvName.setText(org.getName());

        if (compact) {
            h.tvMeta.setText(OrgData.getRecommendationReason(org));
        } else {
            h.tvSummary.setText(org.getSummary());
            h.tvMeta.setText(h.itemView.getContext()
                    .getString(R.string.members_count, org.getMemberCount()));
        }

        h.chipTags.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(h.itemView.getContext());
        int shown = 0;
        for (String tag : org.getTags()) {
            if (compact && shown == MAX_TAGS_COMPACT) break;
            Chip chip = (Chip) inflater.inflate(R.layout.chip_tag, h.chipTags, false);
            chip.setText(tag);
            if (compact) chip.setChipBackgroundColorResource(R.color.white);
            h.chipTags.addView(chip);
            shown++;
        }

        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onOrgClick(org);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvLogo, tvName, tvSummary, tvMeta;
        final ChipGroup chipTags;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLogo = itemView.findViewById(R.id.tvLogo);
            tvName = itemView.findViewById(R.id.tvName);
            tvSummary = itemView.findViewById(R.id.tvSummary); // null in the compact layout
            tvMeta = itemView.findViewById(R.id.tvMeta);
            chipTags = itemView.findViewById(R.id.chipTags);
        }
    }
}
