/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.models;

/**
 *  The Pedigree class is used to fetch the correct information from the user to store this in the database.
 *
 * @author Martijn van der Werff & Dennis Scheper
 * @version 1.0
 * @since 2021-02-03
 */

public class Pedigree {
    private int pedigreeID;
    private String title;
    private String createdDate;
    private String lastModified;
    private String notes;
    private String jsonData;

    public Pedigree(int pedigreeID, String title, String createdDate,
                    String lastModified, String notes, String jsonData) {
        this.pedigreeID = pedigreeID;
        this.title = title;
        this.createdDate = createdDate;
        this.lastModified = lastModified;
        this.notes = notes;
        this.jsonData = jsonData;
    }

    public void setPedigreeID(int pedigreeID) {
        this.pedigreeID = pedigreeID;
    }

    public int getPedigreeID() {
        return pedigreeID;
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

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getNotes() {
        return notes;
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
                "\nNotes: " + notes +
                "\nData: " + jsonData;
    }
}

