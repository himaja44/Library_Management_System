import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] bookId = new int[20];
        String[] bookName = new String[20];

        int count = 0;
        int choice;

        do {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    bookId[count] = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    bookName[count] = sc.nextLine();

                    count++;

                    System.out.println("Book Added Successfully!");
                    break;

                case 2:

                    if(count == 0) {
                        System.out.println("No Books Available!");
                    }
                    else {
                        System.out.println("\nBook Details:");

                        for(int i = 0; i < count; i++) {

                            System.out.println(
                                "Book ID: " + bookId[i] +
                                " | Book Name: " + bookName[i]
                            );
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Book ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for(int i = 0; i < count; i++) {

                        if(bookId[i] == searchId) {

                            System.out.println("Book Found!");
                            System.out.println("Book ID: " + bookId[i]);
                            System.out.println("Book Name: " + bookName[i]);

                            found = true;
                            break;
                        }
                    }

                    if(!found) {
                        System.out.println("Book Not Found!");
                    }

                    break;

                case 4:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 4);

        sc.close();
    }
}