import java.util.*;


//Main class
public class Digitallibrary {
    static Scanner sc = new Scanner(System.in);
    static List<Book> books = new ArrayList<>();
    static List<Book> issuedBooks = new ArrayList<>();

    public static void main(String[] args) {
        //Sample books
        books.add(new Book(1, "java Programming"));
        books.add(new Book(2, "python Programming"));

        while (true) { 
            System.out.println("\n===== DIGITAL LIBRARY =====");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.println("Enter choice:");

            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    adminMenu();
                    break;
                case 2:
                    usermenu();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
            }
            
        }
    }
    // Admin
    static void adminMenu(){
        int choice;
        do {
            System.out.println("\n___ADMIN MENU ___");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Update Book");
            System.out.println("4. View Books");
            System.out.println("5. Back");

            choice = sc.nextInt();
            switch(choice){
                case 1: addBook(); break;
                case 2: deleteBook(); break;
                case 3: updateBook(); break;
                case 4: viewBooks(); break;

            }
 
        } while (choice != 5);   

    }
    static void addBook(){
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Book Name: ");

        String name = sc.nextLine();

        books.add(new Book(id, name));
        System.out.println("Book Added!");
    }
    static void deleteBook(){
        System.out.println("Enter Book ID to delete: ");
        int id = sc.nextInt();

        books.removeIf(b -> b.id == id);
        System.out.println("Book Dleted!");
    }
    static void updateBook(){
        System.out.println("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for(Book b : books){
            if(b.id == id){
                System.out.print("Enter new name: ");
                b.name = sc.nextLine();
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Book not found!");

    } 
    static void viewBooks(){
        System.out.println("\nAvailable Books:");
        for(Book b : books){
            System.out.println(b.id + " - " + b.name);

        }
    }
    // User
    static void usermenu(){
        int choice;
        do { 
            System.out.println("\n--- User MENU ---");
            System.out.println("1. View Books");
            System.out.println("2. Search Books");
            System.out.println("3. Issue Books");
            System.out.println("4. Return Books");
            System.out.println("5.  Back");

            choice = sc.nextInt();

            switch(choice){
                case 1: viewBooks(); break;
                case 2: searchBook(); break;
                case 3: issueBook(); break;
                case 4: returnBook(); break;
                    
            }

        } while (choice != 5);
    }
    static void searchBook(){
        sc.nextLine();
        System.out.println("Enter book name:");
        String name = sc.nextLine();

        for(Book b : books){
            if(b.name.toLowerCase().contains(name.toLowerCase())){
                System.out.println("Found: " + b.name);
                return;
            }
        }
        System.out.println("Not Found!");
    }
    static void issueBook(){
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        for(Book b : books){
            if(b.id == id){
                issuedBooks.add(b);
                books.remove(b);
                System.out.println("Book issued!");
                return;
            }
        }
        System.out.println("Book not available!");

    }
    static void returnBook(){
        System.out.println("Enter Book ID to return: ");
        int id = sc.nextInt();

        for(Book b : issuedBooks){
            if(b.id == id){
                books.add(b);
                issuedBooks.remove(b);
                System.out.println("Book Returned!");
                return;
            }
        }
        System.out.println("Invalid ID!");

    }
    
}
// Book class
class Book{
    int id;
    String name;

    Book(int id, String name){
        this.id = id;
        this.name = name;
    }
}