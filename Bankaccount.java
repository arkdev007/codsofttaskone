class Bankaccount
{
    double balance;
    Bankaccount( int dep)
    {
        balance=dep;
    }
    void deposit(double dep)
    {
        balance=balance+dep;
    }
    void withdraw(double with)
    {
        if(balance<with)
        {
            System.out.println("Insufficient funds, transaction failed");
        }
        else
        balance=balance-with;
    }
}