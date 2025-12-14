package kibit.lab1;

import java.util.Date;

public class Owner {
    private String name;
    private String surname;
    private Date birthdate;

    public Owner(String name, String surname, Date birthdate) {
        this.name = name;
        this.surname = surname;
        this.birthdate = birthdate;
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public Date getBirthdate() { return birthdate; }
    public void setName(String name) { this.name = name; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setBirthdate(Date birthdate) { this.birthdate = birthdate; }

    public String shortInfo() {
        return name + " " + surname;
    }
 }

