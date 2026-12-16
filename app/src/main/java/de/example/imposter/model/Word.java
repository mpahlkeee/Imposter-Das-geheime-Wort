package de.example.imposter.model;

public class Word {
    private String id;
    private String text;
    private String hint;
    private String categoryId;

    public Word() {
    }

    public Word(String id, String text, String hint, String categoryId) {
        this.id = id;
        this.text = text;
        this.hint = hint;
        this.categoryId = categoryId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getHint() {
        return hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }
}
