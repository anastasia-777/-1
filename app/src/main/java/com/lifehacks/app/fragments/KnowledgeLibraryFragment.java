package com.lifehacks.app.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lifehacks.app.R;
import com.lifehacks.app.adapters.LifehackAdapter;
import com.lifehacks.app.database.DatabaseHelper;
import com.lifehacks.app.models.Category;
import com.lifehacks.app.models.Lifehack;

import java.util.ArrayList;
import java.util.List;

public class KnowledgeLibraryFragment extends Fragment {
    private RecyclerView recyclerView;
    private EditText etSearch;
    private Spinner spinnerCategory;
    private LifehackAdapter adapter;
    private DatabaseHelper db;
    private List<Lifehack> allLifehacks;
    private List<Category> categories;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_knowledge_library, container, false);

        db = new DatabaseHelper(getContext());
        
        recyclerView = view.findViewById(R.id.recyclerViewLifehacks);
        etSearch = view.findViewById(R.id.etSearch);
        spinnerCategory = view.findViewById(R.id.spinnerCategory);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        loadCategories();
        loadLifehacks();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterLifehacks();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterLifehacks();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        return view;
    }

    private void loadCategories() {
        categories = db.getAllCategories();
        List<String> categoryNames = new ArrayList<>();
        categoryNames.add(getString(R.string.all_categories));
        for (Category category : categories) {
            categoryNames.add(category.getName());
        }

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                getContext(), android.R.layout.simple_spinner_item, categoryNames);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(spinnerAdapter);
    }

    private void loadLifehacks() {
        allLifehacks = db.getAllLifehacks();
        adapter = new LifehackAdapter(getContext(), allLifehacks);
        recyclerView.setAdapter(adapter);
    }

    private void filterLifehacks() {
        String searchText = etSearch.getText().toString().toLowerCase();
        int categoryPosition = spinnerCategory.getSelectedItemPosition();

        List<Lifehack> filteredList = new ArrayList<>();

        for (Lifehack lifehack : allLifehacks) {
            boolean matchesSearch = lifehack.getTitle().toLowerCase().contains(searchText) ||
                    lifehack.getDescription().toLowerCase().contains(searchText);

            boolean matchesCategory = categoryPosition == 0 ||
                    lifehack.getCategoryId() == categories.get(categoryPosition - 1).getId();

            if (matchesSearch && matchesCategory) {
                filteredList.add(lifehack);
            }
        }

        adapter.updateList(filteredList);
    }
}
