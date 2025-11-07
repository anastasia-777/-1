package com.lifehacks.app.models;

public class UserStats {
    private int userId;
    private int lifehacksViewed;
    private String popularCategory;

    public UserStats() {
    }

    public UserStats(int userId, int lifehacksViewed, String popularCategory) {
        this.userId = userId;
        this.lifehacksViewed = lifehacksViewed;
        this.popularCategory = popularCategory;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getLifehacksViewed() {
        return lifehacksViewed;
    }

    public void setLifehacksViewed(int lifehacksViewed) {
        this.lifehacksViewed = lifehacksViewed;
    }

    public String getPopularCategory() {
        return popularCategory;
    }

    public void setPopularCategory(String popularCategory) {
        this.popularCategory = popularCategory;
    }
}
