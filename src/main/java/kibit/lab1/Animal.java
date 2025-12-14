package kibit.lab1;

import java.util.ArrayList;
import java.util.List;

public class Animal {
    private String name;
    private AnimalType AnimalType;
    private Owner Owner;
    private List<Visit> Visits;

    public Animal(String name, AnimalType animalType, Owner owner) {
        this.name = name;
        this.AnimalType = animalType;
        this.Owner = owner;
        this.Visits = new ArrayList<>();
    }

    public void addVisit(Visit visit) {
        Visits.add(visit);
    }

    public void printFullInfo() {
        System.out.println("Animal name: " + name);
        System.out.println("Type: " + AnimalType);
        System.out.println("Owner: " + Owner.shortInfo());
        System.out.println("Visits:");
        for (Visit visit : Visits) {
            System.out.println("- " + visit.getService() + ", price: " + visit.getPrice());
        }
    }

    public void printShortInfo() {
        System.out.println(
                "Animal: " + name +
                        ", Owner: " + Owner.getName() +
                        ", Visits count: " + Visits.size()
        );
    }

    public void setName(String name) { this.name = name; }
}
