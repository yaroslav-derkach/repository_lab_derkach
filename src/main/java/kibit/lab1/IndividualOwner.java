package kibit.lab1;

import java.util.Date;

public class IndividualOwner extends Owner {

    private String passportNumber;
    private String address;

    public IndividualOwner(String name, String surname, Date birthDate, String passportNumber, String address) {
        super(name, surname, birthDate);
        this.passportNumber = passportNumber;
        this.address = address;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Passport: " + passportNumber +
                ", Address: " + address;
    }

    // getters / setters
    public String getPassportNumber() { return passportNumber; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
