package nl.bioinf.pedigreetracker.models;

public class IndividualMaker {
    private char identifier; // VB A of simpelweg 1; relatie dan A-B of 1-2
    private String firstName;
    private String lastName;
    private boolean gender;
    private boolean phenotype;
    private boolean deceased;
    private String father;
    private String mother;
    private String relationship; // Arraylist met relationship, as in: relationship = ['partner' : [A-B],
    //                                                    'children' : [C-D-E] ]
    // Hier een string en later in een array stoppen?

    public IndividualMaker(char identifier, String firstName, String lastName, boolean gender,
                           boolean phenotype, boolean deceased, String father, String mother,
                           String relationship) {
        this.identifier = identifier;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.phenotype = phenotype;
        this.deceased = deceased;
        this.father = father;
        this.mother = mother;
        this.relationship = relationship; // Ergens anders definieren?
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

    public void setRelationship(String relationship) {
        this.relationship = relationship;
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

    public String getRelationship() {
        return relationship;
    }

    @Override
    public String toString() {
        return "Individual properties: " +
                "\n - Identifier: " + identifier +
                "\n - Name: " + firstName + lastName +
                "\n - Gender: " + gender +
                "\n - Phenotype: " + phenotype +
                "\n - Deceased: " + deceased +
                "\n - Mother and Father: " + mother + " " + father +
                "\n - Relationships: " + relationship;
    }
}
