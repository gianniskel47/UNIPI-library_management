package Classes;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private int publicationYear;
    private boolean isAvailable;
   
   
    public Book(int id, String title, String author, int publicationYear, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString(){
        return "this is a book";
    }

    public int getId() {
        return id;
    }


    public String getTitle() {
        return title;
    }


    public String getAuthor() {
        return author;
    }


    public int getPublicationYear() {
        return publicationYear;
    }


    public boolean isAvailable() {
        return isAvailable;
    }


    public void setId(int id) {
        this.id = id;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public void setAuthor(String author) {
        this.author = author;
    }


    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }


    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

}
