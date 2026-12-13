package OOPS;

import java.util.ArrayList;
import java.util.List;

abstract class Payment{
    private int txnid;
    private double amount;

    Payment(int txnid , double amount){
        this.txnid = txnid;
        this.amount = amount;
    }

    abstract void processPayment();
    abstract double calculateCharges();

    void displayDetails(){
        System.out.println(this.txnid + " " + this.amount);
    }

    protected double getAmount(){
        return this.amount;
    }
}

class UPI extends Payment{
    String upiId;
    double txnCharges = 0.0;

    UPI(int txnid , double amount , String upiID){
        super(txnid, amount);
        this.upiId = upiID;
    }

    @Override double calculateCharges(){
        return super.getAmount() * this.txnCharges;
    }

    @Override 
    void processPayment(){
        System.out.println("Process Type: UPI" + " " + "\n" + "Total Payable Amount: " + (super.getAmount() + this.calculateCharges()));
    }
}

class Card extends Payment{
    String cardNo;
    double txnCharges = 0.20;

    Card(int txnid , double amount , String cardNo){
        super(txnid, amount);
        this.cardNo = cardNo;
    }

    @Override double calculateCharges(){
        return super.getAmount() * this.txnCharges;
    }

    @Override 
    void processPayment(){
        System.out.println("Process Type: Card" + " " + "\n" + "Total Payable Amount: " + (super.getAmount() + this.calculateCharges()));
    }
}

class NetBanking extends Payment{
    String bankName;
    double txnCharges = 0.10;

    NetBanking(int txnid , double amount , String bankName){
        super(txnid, amount);
        this.bankName = bankName;
    }

    @Override double calculateCharges(){
        return super.getAmount() * this.txnCharges;
    }

    @Override 
    void processPayment(){
        System.out.println("Process Type: Net Banking" + " " + "\n" + "Total Payable Amount: " + (super.getAmount() + this.calculateCharges()));
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Payment u = new UPI(1, 5000, "abc@paytm");
        Payment c = new Card(2, 5000, "123456");
        Payment n = new NetBanking(3, 5000, "PNB");

        List<Payment>arr = new ArrayList<>();
        arr.add(u);
        arr.add(c);
        arr.add(n);

        for (Payment payment : arr) {
            payment.processPayment();;
            System.out.println();
            System.out.println(payment.calculateCharges());
            System.out.println();
        }
    }
}
