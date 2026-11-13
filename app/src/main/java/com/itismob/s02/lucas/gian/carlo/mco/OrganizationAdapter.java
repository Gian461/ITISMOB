package com.itismob.s02.lucas.gian.carlo.mco;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class OrganizationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Organization org);
    }

    private final boolean isHorizontal;
    private final OnItemClickListener listener;
    private List<Organization> items = new ArrayList<>();

    public OrganizationAdapter(boolean isHorizontal, OnItemClickListener listener) {
        this.isHorizontal = isHorizontal;
        this.listener = listener;
    }

    public void setItems(List<Organization> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // TODO: Inflate your individual RecyclerView item layout (e.g., R.layout.item_organization) here
        View view = new View(parent.getContext());
        return new RecyclerView.ViewHolder(view) {};
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Organization org = items.get(position);

        // TODO: Bind the Organization data to the holder's views here

        holder.itemView.setOnClickListener(v -> listener.onItemClick(org));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}