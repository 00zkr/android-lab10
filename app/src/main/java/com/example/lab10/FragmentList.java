package com.example.lab10;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;

public class FragmentList extends ListFragment {
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String[] items = {
                "Morning layout review",
                "Fragment transaction practice",
                "Drawer menu icon check",
                "ListFragment adapter",
                "Toolbar toggle",
                "Clean screenshots",
                "README polish",
                "Debug build"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireActivity(),
                android.R.layout.simple_list_item_1,
                items
        );
        setListAdapter(adapter);
    }
}
