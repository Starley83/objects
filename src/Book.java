public class Book {
    private String title;
    private Author author;
    private int publishingYear;

    public Book(String title, Author author, int year) {
        this.title = title;
        this.author = author;
        this.publishingYear = year;
    }

    public String getTitle() {
        return this.title;
    }

    public Author getAuthor() {
        return this.author;
    }

    public int getPublishingYear() {
        return this.publishingYear;
    }

    public void setPublishingYear(int year) {
        this.publishingYear = year;
    }
}

