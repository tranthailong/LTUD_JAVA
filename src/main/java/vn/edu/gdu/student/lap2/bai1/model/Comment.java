package vn.edu.gdu.student.lap2.bai1.model;

public class Comment {

    private String author;
    private String text;

    public Comment() {
    }

    public Comment(String author, String text) {
        this.author = author;
        this.text = text;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "Main{" +
                "author='" + author + '\'' +
                ", text='" + text + '\'' +
                '}';
    }
}