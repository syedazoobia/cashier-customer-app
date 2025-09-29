package model;

public class Customer extends Person{
    private double walletBalance;
    private double amountpaid;

    public Customer(String name, double cash){
        super(name);
        this.walletBalance = cash;
    }

    public void pay(double amount){
        if(amount > walletBalance){
            throw new IllegalArgumentException("not enough money");
        }
        amountpaid = amount;
        walletBalance -= amount;
    }

    public void receivechange(double amount){
        walletBalance += amount;
    }

    @Override
    public  String getname(){
        return super.getname();
    }

    public int getamountpaid(){
        return (int) amountpaid;
    }

    public double getWalletBalance(){
        return walletBalance;
    }
}