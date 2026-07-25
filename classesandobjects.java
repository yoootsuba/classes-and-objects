import java.util.*;

class Book {
    String title;
    String author;
    int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public void display() {
        System.out.printf("%-15s %-15s %-5d%n", title, author, year);
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(String title, String author, int year) {
        books.add(new Book(title, author, year));
        System.out.println("Book added successfully!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        System.out.println("Book List:");
        System.out.printf("%-15s %-15s %-5s%n", "Title", "Author", "Year");
        for (Book b : books) {
            b.display();
        }
    }

    public void searchBook(String searchTitle) {
        boolean found = false;
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(searchTitle)) {
                found = true;
                System.out.println("Book found!");
                System.out.println("Title: " + b.title);
                System.out.println("Author: " + b.author);
                System.out.println("Year: " + b.year);
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found!");
        }
    }
}

public class classesandobjects {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\nMenu");
            System.out.println("1 - Add Book");
            System.out.println("2 - Display Book");
            System.out.println("3 - Search Book");
            System.out.println("4 - Exit");
            System.out.print("Enter choice: ");
            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number between 1 and 4: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    String title;
                    do {
                        System.out.print("Enter title: ");
                        title = sc.nextLine().trim();
                        if (title.isEmpty()) System.out.println("Title cannot be blank.");
                    } while (title.isEmpty());

                    String author;
                    do {
                        System.out.print("Enter author: ");
                        author = sc.nextLine().trim();
                        if (author.isEmpty()) System.out.println("Author cannot be blank.");
                    } while (author.isEmpty());

                    int year = 0;
                    boolean validYear = false;
                    while (!validYear) {
                        System.out.print("Enter year (1000 to 2026): ");
                        if (sc.hasNextInt()) {
                            year = sc.nextInt();
                            if (year >= 1000 && year <= 2026) {
                                validYear = true;
                            } else {
                                System.out.println("Year must be between 1000 and 2026.");
                            }
                        } else {
                            System.out.println("Year must be a valid number.");
                            sc.next();
                        }
                    }
                    library.addBook(title, author, year);
                    sc.nextLine();
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    String searchTitle;
                    do {
                        System.out.print("Enter a book to search: ");
                        searchTitle = sc.nextLine().trim();
                        if (searchTitle.isEmpty()) System.out.println("Search title cannot be blank.");
                    } while (searchTitle.isEmpty());
                    library.searchBook(searchTitle);
                    break;

                case 4:
                    System.out.println("Byebye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
