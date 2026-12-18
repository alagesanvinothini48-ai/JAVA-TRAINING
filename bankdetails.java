public class bankdetails {
    String name;
    int accountnumber;
    int transactionamount;
    int balance;

    void displaybank(){
        System.out.println("personname:" + name);
        System.out.println("personacountnumber:" + accountnumber);
        System.out.println("persontransactionamount:" + transactionamount);
        System.out.println("personbalance:" + balance);
    }
public static void main(String[] agrs){
    bankdetails s1 = new bankdetails();
    s1.name="arun";
    s1.accountnumber=2345678;
    s1.transactionamount=50000;
    s1.balance=30000;
    s1.displaybank();
}
    
}
