package com.itismob.s02.lucas.gian.carlo.mco;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/** Filter menu: pick one or more tags to narrow the organization directory. */
public class FilterBottomSheet extends BottomSheetDialogFragment {

    public interface Listener {
        void onFiltersApplied(Set<String> selectedTags);
    }

    private static final String ARG_SELECTED = "selected_tags";

    private Listener listener;
    private ChipGroup chipGroup;

    public static FilterBottomSheet newInstance(Set<String> selectedTags) {
        FilterBottomSheet sheet = new FilterBottomSheet();
        Bundle args = new Bundle();
        args.putStringArrayList(ARG_SELECTED, new ArrayList<>(selectedTags));
        sheet.setArguments(args);
        return sheet;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof Listener) listener = (Listener) context;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.sheet_filter, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        chipGroup = view.findViewById(R.id.chipGroupFilters);

        ArrayList<String> selected = requireArguments().getStringArrayList(ARG_SELECTED);
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        for (String tag : OrgData.TAGS) {
            Chip chip = (Chip) inflater.inflate(R.layout.chip_filter, chipGroup, false);
            chip.setId(View.generateViewId());
            chip.setTag(tag);
            chip.setText(getString(R.string.filter_chip_label, tag, OrgData.countForTag(tag)));
            chip.setChecked(selected != null && selected.contains(tag));
            chipGroup.addView(chip);
        }

        view.findViewById(R.id.btnClearFilters).setOnClickListener(v -> chipGroup.clearCheck());

        view.findViewById(R.id.btnApplyFilters).setOnClickListener(v -> {
            Set<String> tags = new LinkedHashSet<>();
            for (int i = 0; i < chipGroup.getChildCount(); i++) {
                Chip chip = (Chip) chipGroup.getChildAt(i);
                if (chip.isChecked()) tags.add((String) chip.getTag());
            }
            if (listener != null) listener.onFiltersApplied(tags);
            dismiss();
        });
    }
}
