package com.lifehacks.app.models;

public class ChecklistItem {
    private int id;
    private int checklistId;
    private String text;
    private boolean completed;

    public ChecklistItem() {
    }

    public ChecklistItem(int id, int checklistId, String text, boolean completed) {
        this.id = id;
        this.checklistId = checklistId;
        this.text = text;
        this.completed = completed;
    }

    public ChecklistItem(int checklistId, String text) {
        this.checklistId = checklistId;
        this.text = text;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getChecklistId() {
        return checklistId;
    }

    public void setChecklistId(int checklistId) {
        this.checklistId = checklistId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
