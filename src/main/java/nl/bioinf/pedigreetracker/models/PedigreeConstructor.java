package nl.bioinf.pedigreetracker.models;

public class PedigreeConstructor {
    private String title;
    private String createdDate;
    private String lastModified;
    private String jsonData;

    public PedigreeConstructor(String title, String createdDate, String lastModified, String jsonData) {
        this.title = title;
        this.createdDate = createdDate;
        this.lastModified = lastModified;
        this.jsonData = jsonData;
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

    public void setLastModified(String lastModified) {
        this.lastModified = lastModified;
    }

    public String getLastModified() {
        return lastModified;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public String getJsonData() {
        return jsonData;
    }

    @Override
    public String toString() {
        return "Title: " + title +
                "\nCreated date: " + createdDate +
                "\nLast modified: " + lastModified +
                "\nData: " + jsonData;
    }
}

