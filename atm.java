import java.util.*;
class atm
{
    Bankaccount acc;
    atm()
    {
        acc=new Bankaccount(10000);
    }
    void main()
    { 
        System.out.println("Welcome");
        atm obj=new atm();
        while(true)
        {
        Scanner sc=new Scanner(System.in);
        System.out.println(" ATM MENU ");
        System.out.println("Option 1: check balance");
        System.out.println("Option 2: deposit money");
        System.out.println("Option 3: Withdraw money");
        System.out.println("4 Exit interface");
        System.out.println("Choose your action");
        int ch=sc.nextInt();
        if(ch==1)
        obj.checkbalance();
        else if(ch==2)
        obj.deposit();
        else if(ch==3)
        obj.withdraw();
        else if(ch==4)
        break;
        }
    }
    void checkbalance()
    {
        System.out.println("Your currrent balance is "+acc.balance);
    }
    void deposit()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter amount to deposit");
        double dep=sc.nextDouble();
        acc.deposit(dep);
    }
    void withdraw()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter amount to withdraw");
        double withdraw=sc.nextDouble();
        acc.withdraw(withdraw);
    }
}