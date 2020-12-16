package nl.bioinf.pedigreetracker.models;

public class IndividualMaker {
    private char identifier; // Might be redundant
    private String firstName;
    private String lastName;
    private boolean gender;
    private boolean phenotype;
    private boolean deceased;
    private String father;
    private String mother;

    public IndividualMaker(char identifier, String firstName, String lastName, boolean gender,
                           boolean phenotype, boolean deceased, String father, String mother) {
        this.identifier = identifier;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.phenotype = phenotype;
        this.deceased = deceased;
        this.father = father;
        this.mother = mother;
    }

    public void setIdentifier(char identifier) {
        this.identifier = identifier;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(boolean gender) {
        this.gender = gender;
    }

    public void setPhenotype(boolean phenotype) {
        this.phenotype = phenotype;
    }

    public void setDeceased(boolean deceased) {
        this.deceased = deceased;
    }

    public void setFather(String father) {
        this.father = father;
    }

    public void setMother(String mother) {
        this.mother = mother;
    }

    public char getIdentifier() {
        return identifier;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public boolean getGender() {
        return gender;
    }

    public boolean getPhenotype() {
        return phenotype;
    }

    public boolean getDeceased() {
        return deceased;
    }

    public String getFather() {
        return father;
    }

    public String getMother() {
        return mother;
    }

    @Override
    public String toString() {
        return "Individual properties: " +
                "\n - Identifier: " + identifier +
                "\n - Name: " + firstName + lastName +
                "\n - Gender: " + gender +
                "\n - Phenotype: " + phenotype +
                "\n - Deceased: " + deceased +
                "\n - Mother and Father: " + mother + " " + father;
    }
}
