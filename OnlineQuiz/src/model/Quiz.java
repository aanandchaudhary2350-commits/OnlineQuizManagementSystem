package model;

public class Quiz {
    private int id;
    private int folderId;
    private String title;

    public Quiz(int id, int folderId, String title) {
        this.id = id;
        this.folderId = folderId;
        this.title = title;
    }

    public int getId() { return id; }
    public int getFolderId() { return folderId; }
    public String getTitle() { return title; }

    @Override
    public String toString() { return title; }
}