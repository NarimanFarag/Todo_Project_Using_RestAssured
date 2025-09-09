package Models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Todo {
    @JsonProperty("isCompleted")
    private boolean isCompleted;
    @JsonProperty("item")
    private String item;

    public Todo() {

    }

    // Constructor
    public Todo(boolean isCompleted, String item) {
        this.item = item;
        this.isCompleted = isCompleted;
    }

    // Getters and Setters
    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public boolean getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

}
