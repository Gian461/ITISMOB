package com.itismob.s02.lucas.gian.carlo.mco;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.Set;

public class FilterBottomSheet extends BottomSheetDialogFragment {

    // Resolves the "method does not override or implement a method from a supertype" error
    public interface Listener {
        void onFiltersApplied(Set<String> tags);
    }

    public static FilterBottomSheet newInstance(Set<String> selectedTags) {
        FilterBottomSheet fragment = new FilterBottomSheet();
        // TODO: Pass the selectedTags to the fragment via Bundle arguments
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // TODO: Inflate your actual bottom sheet layout here
        return new View(getContext());
    }
}