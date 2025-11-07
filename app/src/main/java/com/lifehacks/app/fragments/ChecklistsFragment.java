package com.lifehacks.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lifehacks.app.R;
import com.lifehacks.app.adapters.ChecklistAdapter;
import com.lifehacks.app.database.DatabaseHelper;
import com.lifehacks.app.models.Checklist;

import java.util.List;

public class ChecklistsFragment extends Fragment {
    private RecyclerView recyclerView;
    private ChecklistAdapter adapter;
    private DatabaseHelper db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_checklists, container, false);

        db = new DatabaseHelper(getContext());
        recyclerView = view.findViewById(R.id.recyclerViewChecklists);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        loadChecklists();

        return view;
    }

    private void loadChecklists() {
        List<Checklist> checklists = db.getAllChecklists();
        adapter = new ChecklistAdapter(getContext(), checklists, db);
        recyclerView.setAdapter(adapter);
    }
}
