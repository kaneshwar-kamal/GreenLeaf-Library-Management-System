public interface LibraryManager {
    void addItem(LibraryItem item);
    void removeItem(String id);
    void listItem ();
    void addMemeber(Memeber m);
    void borrowBook(String mid, String id);
    void returnBook(String mid, String id);
    void runMenu();
    void runGUI();
}
