package SkillBuilders;

import java.text.NumberFormat;

public class Account {
    private double balance;
    private Customer cust;

    public Account(double bal, String fName, String lName, String str, String city, String st, String zip) {
        balance = bal;
        cust = new Customer(fName, lName, str, city, st, zip);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amt) {
        balance += amt;
    }

    public void withdrawal(double amt) {
        if (amt <= balance) {
            balance -= amt;
        } else {
            System.out.println("Not enough money in account.");
        }
    }

    public void changeAddress(String street, String city, String state, String zip) {
        cust.changeStreet(street);
        cust.changeCity(city);
        cust.changeState(state);
        cust.changeZip(zip);
    }

    public String toString() {
        String accountString;
        NumberFormat money = NumberFormat.getCurrencyInstance();

        accountString = cust.toString();
        accountString += "Current balance is " + money.format(balance);

        return accountString;
    }
}