package hust.soict.hedspi.Media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media{
    private ArrayList<String> authors = new ArrayList<String>();

    public Book() {
        super();
    }

    public Book(String title, float cost, ArrayList<String> Author){
        super();
        this.title = title;
        this.cost= cost;
        this.authors = Author;
    }

    public void addAuthor(String authorName) {
        if (authors.contains(authorName)) return;

        authors.add(authorName);
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
        }
    }
}
