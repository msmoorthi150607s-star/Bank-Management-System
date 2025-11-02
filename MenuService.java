import java.util.Scanner;

/*
  MenuService.java
  Handles both Admin and Customer menus.
  Now accepts AccountServices instance from Main, so data is shared.
*/

public class MenuService {

    private Scanner in = new Scanner(System.in);
    private AccountServices accountservices;

    // Constructor - receive shared AccountServices from Main
    public MenuService(AccountServices accService) {
        this.accountservices = accService;
    }

    // ==========================
    //        ADMIN MENU
    // ==========================
    public void showAdminMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("====================================");
            System.out.println("            ADMIN MENU              ");
            System.out.println("====================================");
            System.out.println("1. Create New Customer Account");
            System.out.println("2. View All Customer Accounts");
            System.out.println("3. View All Transactions");
            System.out.println("4. Search Transactions by Account Number");
            System.out.println("5. Export Data to File");
            System.out.println("6. Remove Customer Account");
            System.out.println("7. Back to Main Menu");
            System.out.println("====================================");
            System.out.print("Please select an option (1-7): ");

            while (!in.hasNextInt()) {
                System.out.print("Please enter a valid number (1-7): ");
                in.next();
            }
            choice = in.nextInt();
            in.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    accountservices.AddAccount();
                    break;
                case 2:
                    accountservices.ViewAllCustomerAccounts();
                    break;
                case 3:
                    accountservices.viewAllTransBank();
                    break;
                case 4:
                    accountservices.ViewAllTransactions();
                    break;
                case 5:
                    System.out.println("1.Export data of Specific Account ");
                    System.out.println("2.Export Data of all accounts in your Bank ");
                    System.out.println("Enter your choice : ");
                    int option = in.nextInt();
                    in.nextLine();

                    switch(option)
                    {
                        case 1:
                          System.out.println("Enter file name :");
                          String filename = in.nextLine();
                          accountservices.ExportDataofAcc(filename);
                          break;

                        case 2:
                          System.out.println("Enter file name :");
                          String fileName = in.nextLine();
                          accountservices.ExportDataOfAll(fileName);
                          break;

                        default :
                          System.out.println("Invalid choice !");
                          break;
                    }


                    break;
                case 6:
                    accountservices.RemoveAccount();
                    break;
                case 7:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 7);
    }

    // ==========================
    //       CUSTOMER MENU
    // ==========================
    public void showCustomerMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("====================================");
            System.out.println("           CUSTOMER MENU            ");
            System.out.println("====================================");
            System.out.println("1. View Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Check Balance");
            System.out.println("6. View Transaction History");
            System.out.println("7. Back to Main Menu");
            System.out.println("====================================");
            System.out.print("Please select an option (1-7): ");

            while (!in.hasNextInt()) {
                System.out.print("Please enter a valid number (1-7): ");
                in.next();
            }
            choice = in.nextInt();
            in.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = in.nextLine();
                    if (accountservices.getAccountCredentials().containsKey(accNo)) {
                        Accounts acc = accountservices.getAccountCredentials().get(accNo);
                        System.out.println("------------------------------------");
                        System.out.println("Account Holder : " + acc.getUsername());
                        System.out.println("Account Number : " + acc.getAccno());
                        System.out.println("Email          : " + acc.getEmail());
                        System.out.println("Mobile         : " + acc.getMnumber());
                        System.out.println("Balance        : " + acc.getBalance());
                        System.out.println("------------------------------------");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 2:
                    accountservices.DepositMoney();
                    break;

                case 3:
                    accountservices.WithDrawMoney();
                    break;

                case 4:
                    accountservices.TranferFunds();
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    String balAcc = in.nextLine();
                    if (accountservices.getAccountCredentials().containsKey(balAcc)) {
                        Accounts acc = accountservices.getAccountCredentials().get(balAcc);
                        System.out.println("Current Balance: " + acc.getBalance());
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6:
                    accountservices.ViewAllTransactions();
                    break;

                case 7:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 7);
    }
}
