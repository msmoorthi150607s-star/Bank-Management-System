import java.time.LocalDate;

public class Transactions {
    private String accountNo;
    private String transactionId;
    private double deposit;
    private double withdraw;
    private LocalDate date;   // to store transaction date

    // Default constructor
    public Transactions() {}

    // Parameterized constructor
    public Transactions(String accountNo, String transactionId, double deposit, double withdraw, LocalDate date) {
        this.accountNo = accountNo;
        this.transactionId = transactionId;
        this.deposit = deposit;
        this.withdraw = withdraw;
        this.date = date;
    }

    // Getters
    public String getAccountNo() { return accountNo; }
    public String getTransactionId() { return transactionId; }
    public double getDeposit() { return deposit; }
    public double getWithdraw() { return withdraw; }
    public LocalDate getDate() { return date; }

    // Setters
    public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public void setDeposit(double deposit) { this.deposit = deposit; }
    public void setWithdraw(double withdraw) { this.withdraw = withdraw; }
    public void setDate(LocalDate date) { this.date = date; }

    // toString for easy printing
    @Override
    public String toString() {
        return "Transaction ID: " + transactionId +
               ", Account No: " + accountNo +
               ", Deposit: " + deposit +
               ", Withdraw: " + withdraw +
               ", Date: " + date;
    }
}
