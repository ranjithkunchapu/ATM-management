import java.util.*;
class Bank
{
    double balance=10000;
    double deposit(double amount)
    {
        if(amount>0)
        {
            balance+=amount;
            System.out.println("Successfully deposited amount inr : "+amount);
        }
        else
            System.out.println("amount cant be negative");
            
            return balance;
    }
    double withdraw(double amount)
    {
        if(balance>=amount)
        {
            balance-=amount;
            System.out.println("Transaction Successfull withdrawn amount : "+amount);
        }
        else
            System.out.println("Insufficient funds");
            
            return balance;
    }
    void balanceEnquiry()
    {
        System.out.println("current balance : "+balance);
    }
}
public class User extends Bank
{
    static Scanner sc=new Scanner(System.in);
    void transaction()
    {
        System.out.println("1 - deposit\n2 - withdraw\n3 - check balance");
        int n=sc.nextInt();
        if(n==1)
        {
            System.out.print("enter deposit amount : ");
            System.out.println("Available balance : "+deposit(sc.nextDouble()));
        }
        else if(n==2)
        {
            System.out.print("enter withdraw amount : ");
            System.out.println("Available balance : "+withdraw(sc.nextDouble()));
        }
        else if(n==3)
        {
            balanceEnquiry();
        }
        else
            System.out.println("Invalid choice ");
            
        System.out.print("press 1 to do another transaction or any key to exit : ");
        char ch=sc.next().charAt(0);
        if(ch=='1')
        {
            transaction();
        }
        else
            System.out.println("Thank you have a nyc day :)");
    }
	public static void main(String[] args) {
		new User().transaction();
	}
}