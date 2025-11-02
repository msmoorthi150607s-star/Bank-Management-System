import java.util.Scanner;

/*
  Mariammal Indian Bank Interface
  Main class – Entry point for the program.
*/

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("====================================  ");
        System.out.println("   DEVELOPED BY SUNDARAMOORTHI M   ");
        System.out.println("   BCA SEMESTER : 3");
        System.out.println("   ROLL NO : 24UCA143");

        System.out.println("====================================  ");

        // Shared account service for both Admin and Customer
        AccountServices accountServices = new AccountServices();

        // Pass the same account service to menu
        MenuService menuService = new MenuService(accountServices);

        System.out.println("====================================");
        System.out.println("   WELCOME TO MENAKA BANKS PVT LTD  ");
        System.out.println("====================================");

        int choice;
        int ch;

        do {
            System.out.println();
            System.out.println("Who are you?");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.print("Enter your choice: ");

            while (!in.hasNextInt()) {
                System.out.print("Please enter 1 or 2: ");
                in.next();
            }
            choice = in.nextInt();
            in.nextLine(); // consume newline

            switch (choice) {

                // ------------------- ADMIN SECTION -------------------
                case 1:
                    System.out.print("Enter Admin ID: ");
                    int adminId = in.nextInt();
                    in.nextLine(); // consume newline

                    System.out.print("Enter Admin Password: ");
                    String adminPass = in.nextLine();

                    if (adminId == 1234 && adminPass.equals("admin@123")) {
                        System.out.println(" Admin Login Successful!");
                        menuService.showAdminMenu();
                    } else {
                        System.out.println(" Invalid Admin Credentials!");
                    }
                    break;

                // ------------------- CUSTOMER SECTION -------------------
                case 2:
                    System.out.println("1. New Customer");
                    System.out.println("2. Existing Customer");
                    System.out.print("Enter your choice: ");

                    int custChoice = in.nextInt();
                    in.nextLine(); // consume newline

                    switch (custChoice) {
                        case 1:
                            System.out.println("Please contact admin to create your account.");
                            break;

                        case 2:
                            System.out.print("Enter your User Account : ");
                            String useracc = in.nextLine();

                            System.out.print("Enter your Password (Last 3 digits of your account number): ");
                            String pass = in.nextLine();

                            // login check
                            if (accountServices.getAccountCredentials().containsKey(useracc)) {
                                Accounts acc = accountServices.getAccountCredentials().get(useracc);

                                if (acc.getPassword().equals(pass)) {
                                    System.out.println(" Login Successful!");
                                    menuService.showCustomerMenu();
                                } else {
                                    System.out.println(" Incorrect Password!");
                                }
                            } else {
                                System.out.println(" Account not found!");
                            }
                            break;

                        default:
                            System.out.println("Invalid Choice! Please select a valid option.");
                            break;
                    }
                    break;

                default:
                    System.out.println("Invalid Choice! Please select 1 or 2.");
                    break;
            }

            System.out.print("Do you want to continue? (1.Yes 2.No): ");
            while (!in.hasNextInt()) {
                System.out.print("Please enter 1 or 2: ");
                in.next();
            }
            ch = in.nextInt();

        } while (ch == 1);

        in.close();
        System.out.println("\nThank you for using MENAKA BANKS PVT LTD. Have a great day!");
    }
}
