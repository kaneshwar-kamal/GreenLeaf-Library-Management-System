public class Book  extends LibraryItem{
    private String downloadLink;
    private double fileSizeMb;

    public Book(String itemId, String title, String author, boolean available,String downloadLink,double fileSizeMb){
        super(itemId,title,author,available);
        this.downloadLink = downloadLink;
        this.fileSizeMb = fileSizeMb;
    }

    public String getDownloadLink() {
        return downloadLink;
    }

    public void setDownloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }

    public double getFileSizeMb() {
        return fileSizeMb;
    }

    public void setFileSizeMb(double fileSizeMb) {
        this.fileSizeMb = fileSizeMb;
    }

    @Override
    public String getDetails() {
        return ("downloadLink -"+ downloadLink +" fileSizeMb"+ fileSizeMb);
    }
}

//identify the suitable data structure to store data in the library system (arrays hashmap)
// implementation of 6 classes