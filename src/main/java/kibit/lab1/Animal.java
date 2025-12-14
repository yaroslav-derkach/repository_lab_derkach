package kibit.lab1;

import java.util.ArrayList;
import java.util.List;

public class Animal {

    private String name;
    private AnimalType AnimalType;
    private Owner Owner;
    private List<Visit> Visits;

    public Animal(String name, AnimalType AnimalType, Owner owner) {
        this.name = name;
        this.AnimalType = AnimalType;
        this.Owner = Owner;
        this.Visits = new ArrayList<>();
    }

    public void addVisit(Visit visit) {
        Visits.add(visit);
    }

    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", AnimalType=" + AnimalType +
                ", owner=" + Owner +
                ", VisitsCount=" + Visits.size() +
                '}';
    }

    // getters / setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
