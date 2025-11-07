package com.lifehacks.app.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.lifehacks.app.models.Category;
import com.lifehacks.app.models.Checklist;
import com.lifehacks.app.models.ChecklistItem;
import com.lifehacks.app.models.Lifehack;
import com.lifehacks.app.models.User;
import com.lifehacks.app.models.UserStats;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "lifehacks.db";
    private static final int DATABASE_VERSION = 1;

    // Tables
    private static final String TABLE_USERS = "users";
    private static final String TABLE_CATEGORIES = "categories";
    private static final String TABLE_LIFEHACKS = "lifehacks";
    private static final String TABLE_CHECKLISTS = "checklists";
    private static final String TABLE_CHECKLIST_ITEMS = "checklist_items";
    private static final String TABLE_USER_VIEWS = "user_views";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Users table
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL)");

        // Categories table
        db.execSQL("CREATE TABLE " + TABLE_CATEGORIES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "icon TEXT)");

        // Lifehacks table
        db.execSQL("CREATE TABLE " + TABLE_LIFEHACKS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "description TEXT NOT NULL, " +
                "category_id INTEGER, " +
                "FOREIGN KEY(category_id) REFERENCES " + TABLE_CATEGORIES + "(id))");

        // Checklists table
        db.execSQL("CREATE TABLE " + TABLE_CHECKLISTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "description TEXT)");

        // Checklist items table
        db.execSQL("CREATE TABLE " + TABLE_CHECKLIST_ITEMS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "checklist_id INTEGER, " +
                "text TEXT NOT NULL, " +
                "completed INTEGER DEFAULT 0, " +
                "FOREIGN KEY(checklist_id) REFERENCES " + TABLE_CHECKLISTS + "(id))");

        // User views table (for statistics)
        db.execSQL("CREATE TABLE " + TABLE_USER_VIEWS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER, " +
                "lifehack_id INTEGER, " +
                "category_id INTEGER, " +
                "viewed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY(user_id) REFERENCES " + TABLE_USERS + "(id), " +
                "FOREIGN KEY(lifehack_id) REFERENCES " + TABLE_LIFEHACKS + "(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER_VIEWS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CHECKLIST_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CHECKLISTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LIFEHACKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // User methods
    public long registerUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);
        return db.insert(TABLE_USERS, null, values);
    }

    public User loginUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null,
                "username = ? AND password = ?",
                new String[]{username, password}, null, null, null);

        User user = null;
        if (cursor.moveToFirst()) {
            user = new User(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("username")),
                    cursor.getString(cursor.getColumnIndexOrThrow("password"))
            );
        }
        cursor.close();
        return user;
    }

    public boolean userExists(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, "username = ?",
                new String[]{username}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Category methods
    public long addCategory(String name, String icon) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("icon", icon);
        return db.insert(TABLE_CATEGORIES, null, values);
    }

    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CATEGORIES, null, null, null, null, null, "name");

        while (cursor.moveToNext()) {
            Category category = new Category(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    cursor.getString(cursor.getColumnIndexOrThrow("icon"))
            );
            categories.add(category);
        }
        cursor.close();
        return categories;
    }

    // Lifehack methods
    public long addLifehack(String title, String description, int categoryId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("description", description);
        values.put("category_id", categoryId);
        return db.insert(TABLE_LIFEHACKS, null, values);
    }

    public List<Lifehack> getAllLifehacks() {
        List<Lifehack> lifehacks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        String query = "SELECT l.*, c.name as category_name FROM " + TABLE_LIFEHACKS + " l " +
                "LEFT JOIN " + TABLE_CATEGORIES + " c ON l.category_id = c.id";
        Cursor cursor = db.rawQuery(query, null);

        while (cursor.moveToNext()) {
            Lifehack lifehack = new Lifehack(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("category_id"))
            );
            lifehack.setCategoryName(cursor.getString(cursor.getColumnIndexOrThrow("category_name")));
            lifehacks.add(lifehack);
        }
        cursor.close();
        return lifehacks;
    }

    public List<Lifehack> getLifehacksByCategory(int categoryId) {
        List<Lifehack> lifehacks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        String query = "SELECT l.*, c.name as category_name FROM " + TABLE_LIFEHACKS + " l " +
                "LEFT JOIN " + TABLE_CATEGORIES + " c ON l.category_id = c.id " +
                "WHERE l.category_id = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(categoryId)});

        while (cursor.moveToNext()) {
            Lifehack lifehack = new Lifehack(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("category_id"))
            );
            lifehack.setCategoryName(cursor.getString(cursor.getColumnIndexOrThrow("category_name")));
            lifehacks.add(lifehack);
        }
        cursor.close();
        return lifehacks;
    }

    public Lifehack getRandomLifehack() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT l.*, c.name as category_name FROM " + TABLE_LIFEHACKS + " l " +
                "LEFT JOIN " + TABLE_CATEGORIES + " c ON l.category_id = c.id " +
                "ORDER BY RANDOM() LIMIT 1";
        Cursor cursor = db.rawQuery(query, null);

        Lifehack lifehack = null;
        if (cursor.moveToFirst()) {
            lifehack = new Lifehack(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("category_id"))
            );
            lifehack.setCategoryName(cursor.getString(cursor.getColumnIndexOrThrow("category_name")));
        }
        cursor.close();
        return lifehack;
    }

    // Checklist methods
    public long addChecklist(String title, String description) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("description", description);
        return db.insert(TABLE_CHECKLISTS, null, values);
    }

    public long addChecklistItem(int checklistId, String text) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("checklist_id", checklistId);
        values.put("text", text);
        values.put("completed", 0);
        return db.insert(TABLE_CHECKLIST_ITEMS, null, values);
    }

    public List<Checklist> getAllChecklists() {
        List<Checklist> checklists = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CHECKLISTS, null, null, null, null, null, "id");

        while (cursor.moveToNext()) {
            Checklist checklist = new Checklist(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    cursor.getString(cursor.getColumnIndexOrThrow("description"))
            );
            checklist.setItems(getChecklistItems(checklist.getId()));
            checklists.add(checklist);
        }
        cursor.close();
        return checklists;
    }

    public List<ChecklistItem> getChecklistItems(int checklistId) {
        List<ChecklistItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CHECKLIST_ITEMS, null,
                "checklist_id = ?", new String[]{String.valueOf(checklistId)},
                null, null, "id");

        while (cursor.moveToNext()) {
            ChecklistItem item = new ChecklistItem(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("checklist_id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("text")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("completed")) == 1
            );
            items.add(item);
        }
        cursor.close();
        return items;
    }

    public void toggleChecklistItem(int itemId, boolean completed) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("completed", completed ? 1 : 0);
        db.update(TABLE_CHECKLIST_ITEMS, values, "id = ?", new String[]{String.valueOf(itemId)});
    }

    // Statistics methods
    public void recordLifehackView(int userId, int lifehackId, int categoryId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("lifehack_id", lifehackId);
        values.put("category_id", categoryId);
        db.insert(TABLE_USER_VIEWS, null, values);
    }

    public UserStats getUserStats(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        UserStats stats = new UserStats();
        stats.setUserId(userId);

        // Get total views
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(DISTINCT lifehack_id) as count FROM " + TABLE_USER_VIEWS +
                " WHERE user_id = ?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            stats.setLifehacksViewed(cursor.getInt(0));
        }
        cursor.close();

        // Get popular category
        cursor = db.rawQuery(
                "SELECT c.name, COUNT(*) as count FROM " + TABLE_USER_VIEWS + " v " +
                "JOIN " + TABLE_CATEGORIES + " c ON v.category_id = c.id " +
                "WHERE v.user_id = ? GROUP BY v.category_id ORDER BY count DESC LIMIT 1",
                new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            stats.setPopularCategory(cursor.getString(0));
        } else {
            stats.setPopularCategory("Нет данных");
        }
        cursor.close();

        return stats;
    }
}
