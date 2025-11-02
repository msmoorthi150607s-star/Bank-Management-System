import java.util.ArrayList;
import java.util.List;

import javax.swing.TransferHandler.TransferSupport;

public class Accounts {
    private String Username;
    private String DateOfBirth;
    private String Mnumber;
    private String email;
    private String UserId;
    private String accno;
    private String password;
    private double balance;   // account balance

    // Each account has its own transaction history
    private ArrayList<Transactions> transactions = new ArrayList<>();

    // Constructor
    public Accounts(String username, String dateofbirth, String mnumber, String email,  String userid, String accno, String pass) {
        this.Username = username;
        this.DateOfBirth = dateofbirth;
        this.Mnumber = mnumber;
        this.email = email;
        this.UserId = userid;
        this.accno = accno;
        this.password = pass;
        this.balance = 0.0; // start with zero balance
    }

    // Getters
    public String getUsername() { return Username; }
    public String getDateOfBirth() { return DateOfBirth; }
    public String getMnumber() { return Mnumber; }
    public String getEmail() { return email; }
    public String getUserId() { return UserId; }
    public String getAccno() { return accno; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public ArrayList<Transactions> getTransactions() { return transactions; }

    // Setters
    public void setUsername(String username) { this.Username = username; }
    public void setDateOfBirth(String dateOfBirth) { this.DateOfBirth = dateOfBirth; }
    public void setMnumber(String mnumber) { this.Mnumber = mnumber; }
    public void setEmail(String email) { this.email = email; }
    public void setUserId(String userId) { this.UserId = userId; }
    public void setAccno(String accno) { this.accno = accno; }
    public void setPassword(String password) { this.password = password; }
    public void setBalance(double balance) { this.balance = balance; }

    
   

    // Add a transaction to this account
    public void addTransaction(Transactions t) {
        this.transactions.add(t);
    }
}
