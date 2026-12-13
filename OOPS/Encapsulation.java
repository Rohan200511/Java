package OOPS;

class BankAccount{
    private String name;
    final private int accountNo;
    private double balance;
    private static int count = 0;

    BankAccount(String name , int accountNo , double balance){
        this.accountNo = accountNo;
        if(balance < 0) {
            System.out.println("Balance can't be -ve");
            return;
        }
        if(name.isBlank() || name.isEmpty() || name.length() == 0) {
            System.out.println("Please Enter name correctly");
            return;
        }
        this.name = name;
        this.balance = balance;

        count++;
    }

    void Deposit(double balance){
        if(balance <= 0) System.out.println("Deposit amount can't be -ve or 0");
        else{
            this.balance += balance;
            System.out.println("Deposit successful. Updated balance is: " + this.balance);
        }
    }

    void withdraw(double balance){
        if(balance <= 0 || balance >= this.balance) System.out.println("Invalid Amount..... Try Again..");
        else{
            this.balance -= balance;
            System.out.println("Withdrawn Successfull. Updated Balance is: " + this.balance);
        }
    }

    void transfer(double amount , BankAccount receiver){
        if(amount > this.balance) System.out.println("Insufficient Balance");
        else if(amount <= 0) System.out.println("Invalid Amount");
        else{
            this.balance -= amount;
            receiver.balance += amount;

            System.out.println("Transfer Successful of amount " + amount + " from " + this.accountNo +". Updated Balance is: " + this.balance);
        }
    }

    void nameChange(String newName){
        if(this.name == newName) System.out.println("Already the same Name...");
        else if(newName.isEmpty() || newName.isBlank()) System.out.println("Invalid Name");
        else{
            String oldName = this.name;
            this.name = newName;

            System.out.println("Name changed Successfully from " + oldName + " to " + newName);
        }
    }

    void displayDetails(){
        System.out.println(this.name + " " + this.accountNo + " " + balance);
    }

    static void displayCount(){
        System.out.println("Total Accounts created: " + count);
    }
}

public class Encapsulation{
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("Rohan" , 122105, 5000);
        BankAccount b2 = new BankAccount("Arjun", 201310, 3000);

        b1.displayDetails();
        b2.displayDetails();
        
        b1.Deposit(2000);
        b1.Deposit(-500);
        b1.Deposit(0);
        b1.withdraw(1500);
        b1.withdraw(6000);
        b1.withdraw(-100);
        b1.withdraw(0);
        
        b1.transfer(2000, b2);
        b1.transfer(4000, b2);
        b1.transfer(-500, b2);
        b1.transfer(0, b2);

        b1.nameChange("");
        b1.nameChange("   ");

        BankAccount.displayCount();

        b1.displayDetails();
        b2.displayDetails();

    }
}