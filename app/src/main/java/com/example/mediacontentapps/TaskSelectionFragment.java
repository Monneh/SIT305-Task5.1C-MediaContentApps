package com.example.mediacontentapps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TaskSelectionFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_task_selection, container, false);
        Button btnSports = view.findViewById(R.id.btnSportsNews);
        Button btnIstream = view.findViewById(R.id.btnIstreamApp);

        btnSports.setOnClickListener(v -> ((MainActivity) requireActivity()).openSportsHome());
        btnIstream.setOnClickListener(v -> ((MainActivity) requireActivity()).openIStreamLogin());
        return view;
    }
}
