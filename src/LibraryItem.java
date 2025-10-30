public abstract class LibraryItem {
    String itemId;
    String title;
    String author;
    boolean available;


    public LibraryItem(String itemId, String title, String author, boolean available) {
        this.author = author;
        this.itemId = itemId;
        this.available = available;
        this.title = title;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getDetails();
    public String toString(){
        return "itemId -"+itemId+"  title -"+title+"  author - "+author+"  available -"+available;
    }
}

