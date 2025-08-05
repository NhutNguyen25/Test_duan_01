package BookManagementJava.Controllers;

import BookManagementJava.Models.Book;
import BookManagementJava.Views.BookViews.SingleBookView;

public class BookController {
    public void single(){
        Book book = new Book();
        book.setName("Nhat");
        SingleBookView singleBookView = new SingleBookView(book);
        singleBookView.render();
    }
}
