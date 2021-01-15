package nl.bioinf.pedigreetracker.models;

public class PedigreeConstructor {
    private char ID;
    private String title;
    private String createdDate;
    private String jsonData;

    public PedigreeConstructor(char ID, String title, String createdDate, String jsonData) {
        this.ID = ID;
        this.title = title;
        this.createdDate = createdDate;
        this.jsonData = jsonData;
    }

    public void setID(char ID) {
        this.ID = ID;
    }

    public char getID() {
        return ID;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public String getJsonData() {
        return jsonData;
    }
}

