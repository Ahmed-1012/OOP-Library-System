
package com.algo.library;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args)
    {
        int choice;
        do{
            displayMenu();
            choice = readInt("Enter choice: ");
            try
            {
                switch(choice)
                {
                    case 1:
                        addItem();
                        break;

                    case 2:
                        addMember();
                        break;

                    case 3:
                        borrowItem();
                        break;

                    case 4:
                        returnItem();
                        break;

                    case 5:
                        library.listCatalog();
                        break;

                    case 6:
                        library.printReport();
                        break;

                    case 7:
                        System.out.println("Exiting Library System...");
                        break;

                    case 8:
                        searchItem();
                        break;

                    case 9:
                        library.listAvailableItems();
                        break;

                    default:
                        System.out.println("Invalid choice. Please choose 1-9.");
                }
            }
            catch(IllegalArgumentException | IllegalStateException e)
            {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();

        } while(choice != 7);

        scanner.close();
    }

    public static void displayMenu()
    {
        System.out.println("===== Library Lending System =====");
        System.out.println("1. Add Item");
        System.out.println("2. Add Member");
        System.out.println("3. Borrow Item");
        System.out.println("4. Return Item");
        System.out.println("5. List Catalog");
        System.out.println("6. Report");
        System.out.println("7. Exit");
        System.out.println("8. Search Item by Title");
        System.out.println("9. Show Available Items");
    }

    public static int readInt(String message)
    {
        while(true)
        {
            System.out.print(message);

            String input = scanner.nextLine();

            try
            {
                return Integer.parseInt(input.trim());
            }
            catch(NumberFormatException e)
            {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    public static void addItem()
    {
        System.out.println("\nChoose item type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = readInt("Enter item type: ");

        if(type < 1 || type > 3)
        {
            System.out.println("Invalid item type.");
            return;
        }

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        LibraryItem item;

        switch(type)
        {
            case 1:
                System.out.print("Enter author: ");
                String author = scanner.nextLine();

                int pages = readInt("Enter number of pages: ");

                item = new Book(title, author, pages);
                break;

            case 2:
                int issueNumber = readInt("Enter issue number: ");

                item = new Magazine(title, issueNumber);
                break;

            case 3:
                int runtime = readInt("Enter runtime in minutes: ");

                item = new DVD(title, runtime);
                break;

            default:
                return;
        }

        library.addItem(item);

        System.out.println("Item added successfully!");
        System.out.println("Generated ID: " + item.getId());
    }

    public static void addMember()
    {
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter member name: ");
        String name = scanner.nextLine();

        int maxAllowed = readInt("Enter maximum allowed items: ");

        Member member = new Member(memberId, name, maxAllowed);

        library.addMember(member);

        System.out.println("Member added successfully!");
    }

    public static void borrowItem()
    {
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();

        try
        {
            library.borrowItem(memberId, itemId);
            System.out.println("Borrowed " + itemId + " to " + memberId + ".");
        }
        catch(LibraryException e)
        {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    public static void returnItem()
    {
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();
        try
        {
            library.returnItem(memberId, itemId);
            System.out.println("Returned " + itemId + " successfully.");
        }
        catch(LibraryException e)
        {
            System.out.println("Could not return: " + e.getMessage());
        }
    }

    public static void searchItem()
    {
        System.out.print("Enter title to search: ");
        String title = scanner.nextLine();

        library.searchItemByTitle(title);
    }
}
