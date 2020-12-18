package nl.bioinf.pedigreetracker.models;

public class IndividualMaker {

    private int key;
    private String n;
    private String s;
    private int m;
    private int f;
    private int ux;
    private int vir;
    private char[] a;

    public IndividualMaker(int key, String n, String s, int m, int f, int ux, int vir, char[] a) {

        this.key =key;
        this.n = n;
        this.s = s;
        this.m = m;
        this.f = f;
        this.ux = ux;
        this.vir = vir;
        this.a = a;

    }

    public void setKey(int key) {
        this.key = key;
    }

    public void setName(String n) {
        this.n = n;
    }

    public void setSex(String s) {
        this.s = s;
    }

    public void setMotherKey(int m) {
        this.m = m;
    }

    public void setFatherKey(int f) {
        this.f = f;
    }

    public void setWife(int ux) {
        this.ux = ux;
    }

    public void setHusband(int vir) {
        this.vir = vir;
    }

    public void setAttributes(char[] a) {
        this.a = a;
    }

    public int getKey() {
        return key;
    }

    public String getName() {
        return n;
    }

    public String getSex() {
        return s;
    }

    public int getMotherKey() {
        return m;
    }

    public int getFatherKey() {
        return f;
    }

    public int getWife() {
        return ux;
    }

    public int getHusband() {
        return vir;
    }

    public char[] getAttributes() {
        return a;
    }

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
}

