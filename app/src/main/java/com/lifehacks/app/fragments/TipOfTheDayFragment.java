package com.lifehacks.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.lifehacks.app.R;
import com.lifehacks.app.database.DatabaseHelper;
import com.lifehacks.app.models.Lifehack;
import com.lifehacks.app.utils.SessionManager;

public class TipOfTheDayFragment extends Fragment {
    private TextView tvTitle, tvDescription, tvCategory;
    private Button btnNextTip, btnMarkViewed;
    private DatabaseHelper db;
    private SessionManager sessionManager;
    private Lifehack currentLifehack;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tip_of_day, container, false);

        db = new DatabaseHelper(getContext());
        sessionManager = new SessionManager(getContext());

        tvTitle = view.findViewById(R.id.tvTipTitle);
        tvDescription = view.findViewById(R.id.tvTipDescription);
        tvCategory = view.findViewById(R.id.tvTipCategory);
        btnNextTip = view.findViewById(R.id.btnNextTip);
        btnMarkViewed = view.findViewById(R.id.btnMarkViewed);

        loadRandomTip();

        btnNextTip.setOnClickListener(v -> loadRandomTip());
        btnMarkViewed.setOnClickListener(v -> markAsViewed());

        return view;
    }

    private void loadRandomTip() {
        currentLifehack = db.getRandomLifehack();
        if (currentLifehack != null) {
            tvTitle.setText(currentLifehack.getTitle());
            tvDescription.setText(currentLifehack.getDescription());
            tvCategory.setText(currentLifehack.getCategoryName());
        }
    }

    private void markAsViewed() {
        if (currentLifehack != null) {
            int userId = sessionManager.getUserId();
            db.recordLifehackView(userId, currentLifehack.getId(), currentLifehack.getCategoryId());
            btnMarkViewed.setEnabled(false);
            btnMarkViewed.setText("✓ Просмотрено");
        }
    }
}
