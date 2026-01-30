public class BankAccount {
    private String ownerName;
   private double balance;

    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public String deposit(double amount){
        if(amount <=0 ){
            return "Сумма должна быть больше 0";
        }
        this.balance += amount;
        return "Сумма " + amount + " успешно внесена";
    }

    public String withdraw(double amount){
        return null;
    }

    public double getBalance(){
        return balance;
    }

    public String printInfo(){
        return ownerName + balance;
    }
}
