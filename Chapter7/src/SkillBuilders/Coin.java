package SkillBuilders;

public class Coin {
    private int faceUp;

    public Coin() {
        faceUp = 0;
    }

    public int showFace() {
        return faceUp;
    }

    public int flipCoin() {
        faceUp = (int) (Math.random() * 2);
        return faceUp;
    }

    @Override
    public String toString() {
        if (faceUp == 0) {
            return "Coin is heads up";
        } else {
            return "Coin is tails up";
        }
    }
}