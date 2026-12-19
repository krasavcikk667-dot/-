package library;

public class Book {
    private static int count;
    private String title;
    private String author;
    private int copies;

    public Book() {
        this("Unknown", "Unknown", 0);
    }

    public Book(String title, String author, int copies) {
        this.setTitle(title);
        this.setAuthor(author);
        this.setCopies(copies);
        count++;
    }

    public String getTitle() { return this.title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return this.author; }
    public void setAuthor(String author) { this.author = author; }

    public int getCopies() { return this.copies; }
    public void setCopies(int copies) { this.copies = Math.max(0, copies); }

    public static int getCount() { return count; }

    public String describe() { return title + " by " + author; }
    public boolean borrow() { if (copies <= 0) return false; copies--; return true; }
}
