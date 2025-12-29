class BankDetails{
    int accountnumber;
    String holdername;
    double balance;
    void getwithdraw(double money)
    {
        if(balance>=money)
        {
            balance-=money;
            System.out.println("can withdraw");
        }
        else{
            System.out.println("not a sufficient balance");
        }
    }
    void candepoist(double money)
    {
        balance+=money;
        System.out.println("can depoist");
    }
    void dispaly()
    {
        System.out.println("Account number:"+accountnumber);
         System.out.println("holdername:"+holdername);
          System.out.println("balance:"+balance);

    }
}
public class bank {
    public static void main(String args[])
    {
        BankDetails b1=new BankDetails();
        b1.accountnumber=101;
        b1.holdername="Poojitha";
        b1.balance=10000;
        b1.getwithdraw(1000);
        b1.candepoist(500);
        b1.dispaly();


    }
}
