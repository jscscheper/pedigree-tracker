package nl.bioinf.pedigreetracker.models;

public class IndividualMaker {
<<<<<<< HEAD
    private char identifier; // Might be redundant
=======
>>>>>>> c9a9716195d799eb4eb236db919c41625949ed88
    private String firstName;
    private String lastName;
    private String gender;
    private String phenotype;
    private String deceased;
    private String father;
    private String mother;

<<<<<<< HEAD
    public IndividualMaker(char identifier, String firstName, String lastName, boolean gender,
                           boolean phenotype, boolean deceased, String father, String mother) {
        this.identifier = identifier;
=======
    public IndividualMaker(String firstName, String lastName, String gender,
                           String phenotype, String deceased, String father, String mother) {
        //this.identifier = identifier;
>>>>>>> c9a9716195d799eb4eb236db919c41625949ed88
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.phenotype = phenotype;
        this.deceased = deceased;
        this.father = father;
        this.mother = mother;
    }

    //public void setIdentifier(int identifier) {
    //    this.identifier = identifier;
    //}

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setPhenotype(String phenotype) {
        this.phenotype = phenotype;
    }

    public void setDeceased(String deceased) {
        this.deceased = deceased;
    }

    public void setFather(String father) {
        this.father = father;
    }

    public void setMother(String mother) {
        this.mother = mother;
    }

<<<<<<< HEAD
    public char getIdentifier() {
        return identifier;
    }
=======
    //public int getIdentifier() {
    //    return identifier;
    //}
>>>>>>> c9a9716195d799eb4eb236db919c41625949ed88

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    public String getPhenotype() {
        return phenotype;
    }

    public String getDeceased() {
        return deceased;
    }

    public String getFather() {
        return father;
    }

    public String getMother() {
        return mother;
    }

<<<<<<< HEAD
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
=======
//    @Override
//    public String toString() {
//        return "Individual properties: " +
//                "\n - Identifier: " + identifier +
//                "\n - Name: " + firstName + lastName +
//                "\n - Gender: " + gender +
//                "\n - Phenotype: " + phenotype +
//                "\n - Deceased: " + deceased +
//                "\n - Mother and Father: " + mother + " " + father +
//                "\n - Relationships: " + relationship;
//    }
>>>>>>> c9a9716195d799eb4eb236db919c41625949ed88
}
