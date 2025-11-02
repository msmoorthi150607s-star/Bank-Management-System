import java.util.ArrayList;
import java.util.Date;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.UUID;

public class AccountServices {
    private Date date;
    private HashMap<String, Accounts> accountCredentials = new HashMap<>(); // hold account credentials


  
    private Scanner in = new Scanner(System.in);

    // Create new account
    public void AddAccount() {
        System.out.println("Enter the name of the new User :");
        String username = in.nextLine();

        System.out.println("Enter User date of birth (MM-dd-yyyy) :");
        String dateinput = in.nextLine();
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yyyy");

        try {
            date = dateFormat.parse(dateinput);
        } catch (Exception e) {
            System.out.println(" Invalid date format. Please use MM-dd-yyyy.");
            return;
        }

        System.out.println("Enter the User Mobile Number :");
        String mnumber = in.nextLine();

        System.out.println("Enter User Email id :");
        String email = in.nextLine();

        System.out.println("Set user Id (YYYY-last 5 digits of mobile number) :");
        String userId = in.nextLine();

        // Generate account number
        String prefix = "MB2025";
        int uniquePart = new Random().nextInt(900000) + 100000; // 6-digit
        String accNo = prefix + uniquePart;

        // Last 3 digits of account number as password
        String pass = accNo.substring(accNo.length() - 3);

        // Create account object
        Accounts accounts = new Accounts(username, dateinput, mnumber, email, userId, accNo, pass);
        accountCredentials.put(accNo, accounts);

        System.out.println("===============================================================");
        System.out.println("WELCOME TO MENAKA BANKS PVT LTD , ACCOUNT CREATED SUCCESSFULLY ");
        System.out.println("===============================================================");
        System.out.println("Account Number : " + accNo);
        System.out.println("Temporary Password (last 3 digits of acc no): " + pass);
    }

    // Remove account
    public void RemoveAccount() {
        System.out.println("Enter Account number to delete :");
        String accno = in.nextLine();

        if (accountCredentials.isEmpty()) {
            System.out.println("No accounts are created since your bank started");
            return;
        }

        if (accountCredentials.containsKey(accno)) {
            accountCredentials.remove(accno);
            System.out.println("Account removed Successfully");
        } else {
            System.out.println("No account found there");
        }
    }

    // View all accounts
    public void ViewAllCustomerAccounts() {
        if (accountCredentials.isEmpty()) {
            System.out.println("No accounts are created since your bank started");
        } else {
            for (Accounts accounts : accountCredentials.values()) {
                System.out.println("Account holder : " + accounts.getUsername());
                System.out.println("Account Number : " + accounts.getAccno());
                System.out.println("Balance : " + accounts.getBalance());
                System.out.println("-----------------------------------");
            }
        }
    }

    // Deposit money
    public void DepositMoney() {
        System.out.println("Enter Account number :");
        String enteredAccNo = in.nextLine();

        if (accountCredentials.containsKey(enteredAccNo)) {
            Accounts acc = accountCredentials.get(enteredAccNo);

            System.out.println("Enter the amount to deposit :");
            double deposit = in.nextDouble();
            in.nextLine(); // consume newline

            // Update balance
            acc.setBalance(acc.getBalance() + deposit);

            // Create a transaction record
            String transId = UUID.randomUUID().toString();
            LocalDate date = LocalDate.now();
            Transactions trans = new Transactions(enteredAccNo, transId, deposit, 0.0, date);

            // Save transaction
            acc.addTransaction(trans);

            System.out.println("Deposit successful! Amount: " + deposit);
            System.out.println(" Current Balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    // Withdraw money
    public void WithDrawMoney() {
        System.out.println("Enter the account No :");
        String wdaccno = in.nextLine();

        if (accountCredentials.containsKey(wdaccno)) {
            Accounts acc = accountCredentials.get(wdaccno);

            System.out.println("Enter amount to withdraw :");
            double wtd = in.nextDouble();
            in.nextLine(); // consume newline

            if (wtd > acc.getBalance()) {
                System.out.println(" Insufficient funds. You are short of: " + (wtd - acc.getBalance()));
                return;
            }

            // Deduct balance
            acc.setBalance(acc.getBalance() - wtd);

            // Create transaction record
            String transId = UUID.randomUUID().toString();
            LocalDate date = LocalDate.now();
            Transactions trans = new Transactions(wdaccno, transId, 0.0, wtd, date);
            acc.addTransaction(trans);

            System.out.println(" Withdraw successful! Amount: " + wtd);
            System.out.println(" Current Balance: " + acc.getBalance());
        } else {
            System.out.println(" No account found with this account number " + wdaccno);
        }
    }

    // View all transactions for an account
    public void ViewAllTransactions() {
        System.out.println("Enter account number :");
        String accNo = in.nextLine();

        if (accountCredentials.containsKey(accNo)) {
            // Retrieve the existing Accounts object from the HashMap using the account number as the key
            Accounts acc = accountCredentials.get(accNo);
            if (acc.getTransactions().isEmpty()) {
                System.out.println("No transactions found for this account.");
            } else {
                for (Transactions t : acc.getTransactions()) {
                    System.out.println(t);
                }
            }
        } else {
            System.out.println(" Account not found!");
        }
    }




// View all transactions in the bank
public void viewAllTransBank() {
    if (accountCredentials.isEmpty()) {
        System.out.println("No accounts exist in the bank.");
        return;
    }

    boolean found = false;

    for (Accounts acc : accountCredentials.values()) {
        List<Transactions> transactions = acc.getTransactions();
        if (transactions != null && !transactions.isEmpty()) {
            System.out.println("Transactions for Account: " + acc.getAccno());
            for (Transactions trans : transactions) {
                System.out.println(trans);
            }
            found = true;
        }
    }

    if (!found) {
        System.out.println("No transactions are in the bank.");
    }
}


// export data of a specific account

// Export data of a specific account
public void ExportDataofAcc(String filename) {
    System.out.println("Enter Account number");
    String acc = in.nextLine();

    if (accountCredentials.containsKey(acc)) {
        System.out.println("Exporting data to file : " + filename);
        Accounts Acc = accountCredentials.get(acc);

        try (FileWriter write = new FileWriter(filename)) {
            // Write account details
            write.write("Account Holder: " + Acc.getUsername() + "\n");
            write.write("Account Number: " + Acc.getAccno() + "\n");
            write.write("Email: " + Acc.getEmail() + "\n");
            write.write("Mobile: " + Acc.getMnumber() + "\n");
            write.write("Balance: " + Acc.getBalance() + "\n");
            write.write("--------------------------------------------------\n");

            // Write transactions
            if (Acc.getTransactions().isEmpty()) {
                write.write("No transactions occurred.\n");
            } else {
                write.write("Transactions:\n");
                for (Transactions t : Acc.getTransactions()) {
                    write.write(t.toString() + "\n");
                }
            }

            System.out.println("Data exported successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    } else {
        System.out.println("Account not found!");
    }
}


// export all accounts data

// Export data of all accounts
public void ExportDataOfAll(String filename) {
    if (accountCredentials.isEmpty()) {
        System.out.println("No accounts exist in the bank.");
        return;
    }

    try (FileWriter write = new FileWriter(filename)) {
        for (Accounts acc : accountCredentials.values()) {
            write.write("Account Holder: " + acc.getUsername() + "\n");
            write.write("Account Number: " + acc.getAccno() + "\n");
            write.write("Email: " + acc.getEmail() + "\n");
            write.write("Mobile: " + acc.getMnumber() + "\n");
            write.write("Balance: " + acc.getBalance() + "\n");
            write.write("--------------------------------------------------\n");

            if (acc.getTransactions().isEmpty()) {
                write.write("No transactions occurred.\n");
            } else {
                write.write("Transactions:\n");
                for (Transactions t : acc.getTransactions()) {
                    write.write(t.toString() + "\n");
                }
            }
            write.write("\n\n");
        }
        System.out.println("All accounts data exported successfully!");
    } catch (IOException e) {
        e.printStackTrace();
    }
}


//Transfer funds accrosss multiple accounts


    
// Transfer funds across multiple accounts
public void TranferFunds() {
    System.out.println("Enter your account : ");
    String YourAcc = in.nextLine();
    System.out.println("Enter Beneficiary Account :");
    String BenificiaryAcc = in.nextLine();

    // Validate sender account
    if (!accountCredentials.containsKey(YourAcc)) {
        System.out.println("Your account not found!");
        return;
    }

    Accounts sender = accountCredentials.get(YourAcc);

    System.out.println("Enter the amount to send: ");
    double amt = in.nextDouble();
    in.nextLine(); // consume newline

    // Check balance
    if (sender.getBalance() < amt) {
        System.out.println("Insufficient funds. You are short of: " + (amt - sender.getBalance()));
        return;
    }

    // Validate beneficiary account
    if (!accountCredentials.containsKey(BenificiaryAcc)) {
        System.out.println("Beneficiary account not found!");
        return;
    }

    Accounts receiver = accountCredentials.get(BenificiaryAcc);

    // Perform transfer
    sender.setBalance(sender.getBalance() - amt);
    receiver.setBalance(receiver.getBalance() + amt);

    // Create transaction records
    String transIdSender = UUID.randomUUID().toString();
    String transIdReceiver = UUID.randomUUID().toString();
    LocalDate date = LocalDate.now();

    // Sender transaction (debit)
    Transactions debit = new Transactions(YourAcc, transIdSender, 0.0, amt, date);
    sender.addTransaction(debit);

    // Receiver transaction (credit)
    Transactions credit = new Transactions(BenificiaryAcc, transIdReceiver, amt, 0.0, date);
    receiver.addTransaction(credit);

    System.out.println("Transfer successful!");
    System.out.println("Amount " + amt + " transferred from " + YourAcc + " to " + BenificiaryAcc);
    System.out.println("Your new balance: " + sender.getBalance());
}






  

    // Getter for hashmap
    public HashMap<String, Accounts> getAccountCredentials() {
        return accountCredentials;
    }
}
