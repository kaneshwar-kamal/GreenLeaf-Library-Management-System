public class EBook  extends LibraryItem{
    private String isbn;
    private int publishedYear;

    public EBook(String itemId, String title, String author, boolean available, String isbn, int publishedYear ){
        super(itemId,title,author,available);
        this.isbn = isbn;
        this.publishedYear = publishedYear;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    @Override
    public String getDetails() {
        return ("String"+ isbn +"Published Year"+ publishedYear);
    }
}
