package SkillBuilders;

import java.util.Scanner;
import java.text.NumberFormat;

public class Bank {

    public static void main(String[] args) {
        Account savingsAccount = new Account(250, "Maria", "Mason", "110 Glen Road",
                "Regina", "SK", "23405");

        Scanner input = new Scanner(System.in);
        double data;
        String street, city, state, zip, answer;

        NumberFormat money = NumberFormat.getCurrencyInstance();

        System.out.println(savingsAccount);

        System.out.print("Enter deposit amount: ");
        data = input.nextDouble();
        savingsAccount.deposit(data);
        System.out.println("Balance is: " + money.format(savingsAccount.getBalance()));

        System.out.print("\nEnter withdrawal amount: ");
        data = input.nextDouble();
        savingsAccount.withdrawal(data);
        System.out.println("\nBalance is: " + money.format(savingsAccount.getBalance()));

        input.nextLine();

        System.out.print("\nIs an address change necessary? (yes/no): ");
        answer = input.nextLine();

        if (answer.equalsIgnoreCase("yes")) {
            System.out.print("Enter new street: ");
            street = input.nextLine();

            System.out.print("Enter new city: ");
            city = input.nextLine();

            System.out.print("Enter new state/province: ");
            state = input.nextLine();

            System.out.print("Enter new zip/postal code: ");
            zip = input.nextLine();

            savingsAccount.changeAddress(street, city, state, zip);

            System.out.println("\nUpdated account information:");
            System.out.println(savingsAccount);
        } else {
            System.out.println("Address was not changed.");
        }

        input.close();
    }
}