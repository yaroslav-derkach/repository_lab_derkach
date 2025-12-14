package kibit.lab1;

import java.util.Date;

public class OrganizationOwner extends Owner {

    private String organizationName;
    private String contactPerson;

    public OrganizationOwner(String name, String surname, Date birthDate, String organizationName, String contactPerson) {
        super(name, surname, birthDate);
        this.organizationName = organizationName;
        this.contactPerson = contactPerson;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Organization: " + organizationName +
                ", Contact: " + contactPerson;
    }

    // getters / setters
    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String organizationName) { this.organizationName = organizationName; }
    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
}
