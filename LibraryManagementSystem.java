import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arrays to store book IDs and names
        int[] bookIDs = new int[100];       // capacity for 100 books
        String[] bookNames = new String[100];
        int count = 0; // keeps track of how many books are added

        int choice;
        do {
            // Menu
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            // Input handling
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // discard invalid input
                System.out.print("Enter your choice: ");
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    if (count < bookIDs.length) {
                        System.out.print("Enter Book ID: ");
                        while (!sc.hasNextInt()) {
                            System.out.println("Invalid input! Please enter a valid integer for Book ID.");
                            sc.next();
                            System.out.print("Enter Book ID: ");
                        }
                        bookIDs[count] = sc.nextInt();
                        sc.nextLine(); // consume newline

                        System.out.print("Enter Book Name: ");
                        bookNames[count] = sc.nextLine();

                        count++;
                        System.out.println("Book added successfully!");
                    } else {
                        System.out.println("Library is full! Cannot add more books.");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No books available in the library.");
                    } else {
                        System.out.println("\n--- List of Books ---");
                        for (int i = 0; i < count; i++) {
                            System.out.println("Book ID: " + bookIDs[i] + " | Book Name: " + bookNames[i]);
                        }
                    }
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("No books available to search.");
                    } else {
                        System.out.print("Enter Book ID to search: ");
                        while (!sc.hasNextInt()) {
                            System.out.println("Invalid input! Please enter a valid integer for Book ID.");
                            sc.next();
                            System.out.print("Enter Book ID to search: ");
                        }
                        int searchID = sc.nextInt();
                        sc.nextLine(); // consume newline

                        boolean found = false;
                        for (int i = 0; i < count; i++) {
                            if (bookIDs[i] == searchID) {
                                System.out.println("Book Found! Name: " + bookNames[i]);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Book with ID " + searchID + " not found.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting the program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select from 1 to 4.");
            }
        } while (choice != 4);

        sc.close();
    }
}
