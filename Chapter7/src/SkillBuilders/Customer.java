package SkillBuilders;

public class Customer {
    private String firstName;
    private String lastName;
    private String street;
    private String city;
    private String state;
    private String zip;

    public Customer(String fName, String lName, String str, String c, String st, String z) {
        firstName = fName;
        lastName = lName;
        street = str;
        city = c;
        state = st;
        zip = z;
    }

    public void changeStreet(String newStreet) {
        street = newStreet;
    }

    public void changeCity(String newCity) {
        city = newCity;
    }

    public void changeState(String newState) {
        state = newState;
    }

    public void changeZip(String newZip) {
        zip = newZip;
    }

    public String toString() {
        String custString;

        custString = firstName + " " + lastName + "\n";
        custString += street + "\n";
        custString += city + ", " + state + " " + zip + "\n";

        return custString;
    }
}