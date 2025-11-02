
public class InsufficientFundException extends Exception{ // user defined exception

private double amount;
InsufficientFundException(double amt)
{
   this. amount = amt;
}

//getter
public double getAmount()
{
    return amount;

}

}