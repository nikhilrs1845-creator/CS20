package SkillBuilders;

public class CoinClient {

    public static void main(String[] args) {
        Coin nickel = new Coin();

        nickel.flipCoin();

        System.out.println(nickel.toString());
    }
}