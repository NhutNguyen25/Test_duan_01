package BookManagementJava.Views.BookViews;

import BookManagementJava.Models.Book;

public class SingleBookView {
    private Book model;
    
    public SingleBookView(Book book) {
        this.model = book;
    }

    public void render(){
        System.out.println("Book detail infomation");
        System.out.println("Id:  "          + model.getId());
        System.out.println("Name:  "        + model.getName());
        System.out.println("Author: "       + model.getAuthor());
        System.out.println("Shell: "        + model.getShell());
        System.out.println("Category: "     + model.getCategory());
        System.out.println("Price: "        + model.getPrice());
    }

}
