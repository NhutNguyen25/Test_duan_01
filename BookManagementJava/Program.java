package BookManagementJava;

import java.util.Scanner;

import BookManagementJava.Controllers.BookController;

public class Program {
    public static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            int request = rootMenu();
            switch (request) {
                case 1:
                    BookController bookController = new BookController();
                    bookController.single();
                    break;
                case 2:
                    System.out.println("The feture is developing");
                    break;
                case 3:
                    System.out.println("The feture is developing");
                    break;
                case 4:
                    System.out.println("The feture is developing");
                    break;
                default:
                    System.out.println("The request is not exist");
                    break;
            }
        }

    }
    private static int rootMenu(){
        System.out.println("---------------------------------LibreryMan----------------------------------");    
        System.out.println(String.format("| %-73s |","1. Single Book"));
        System.out.println(String.format("| %-73s |","2. List Book"));
        System.out.println(String.format("| %-73s |","3. Create Book"));
        System.out.println(String.format("| %-73s |","4. Update Book")); 
        System.out.println("---------------------------------LibreryMan----------------------------------");   
        System.out.println("Request >> ");  
         while(true){
            try
            {
                String value = SC.nextLine();
                int num = Integer.valueOf(value);
                return num;
            }
            catch(Exception NumberFormatException){
                System.out.println("Enter a number please");
            }
        }
 
    }
}
