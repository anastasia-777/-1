package com.lifehacks.app.models;

import java.util.ArrayList;
import java.util.List;

public class Checklist {
    private int id;
    private String title;
    private String description;
    private List<ChecklistItem> items;

    public Checklist() {
        this.items = new ArrayList<>();
    }

    public Checklist(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.items = new ArrayList<>();
    }

    public Checklist(String title, String description) {
        this.title = title;
        this.description = description;
        this.items = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ChecklistItem> getItems() {
        return items;
    }

    public void setItems(List<ChecklistItem> items) {
        this.items = items;
    }

    public void addItem(ChecklistItem item) {
        this.items.add(item);
    }

    public int getProgress() {
        if (items.isEmpty()) return 0;
        int completed = 0;
        for (ChecklistItem item : items) {
            if (item.isCompleted()) completed++;
        }
        return (completed * 100) / items.size();
    }
}
