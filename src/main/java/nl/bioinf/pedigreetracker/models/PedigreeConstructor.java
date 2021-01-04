package nl.bioinf.pedigreetracker.models;

import java.util.Date;

public class PedigreeConstructor {
    private char UserID;
    private String name;
    private int age;
    private Date dateOfBirth;
    private String gender;
    private boolean sick;
    private boolean deceased;
    private String reproduction;
    private String[] relationships;

    public PedigreeConstructor() {
    }

    public PedigreeConstructor(char ID, String name, int age, Date dateOfBirth,
                               String gender, boolean sick, boolean deceased,
                               String reproduction, String[] relationships) {
        this.UserID = ID;
        this.name = name;
        this.age = age;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.sick = sick;
        this.deceased = deceased;
        this.reproduction = reproduction;
        this.relationships = relationships;
    }

    public void setID(char ID) {
        this.UserID = ID;
    }

    public char getID() {
        return UserID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public void setSick(boolean sick) {
        this.sick = sick;
    }

    public boolean getSick() {
        return sick;
    }

    public void setDeceased(boolean deceased) {
        this.deceased = deceased;
    }

    public boolean getDeceased() {
        return deceased;
    }

    public void setReproduction(String reproduction) {
        this.reproduction = reproduction;
    }

    public String getReproduction() {
        return reproduction;
    }

    public void setRelationships(String[] relationships) {
        this.relationships = relationships;
    }

    public String[] getRelationships() {
        return relationships;
    }
}

