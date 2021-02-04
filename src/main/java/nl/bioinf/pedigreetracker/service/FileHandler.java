/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */


package nl.bioinf.pedigreetracker.service;

import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileHandler {
    /**
     * This class handles whenever a user uploads a text file with pedigree data in
     * JSON format and stores it into the database.
     * @param Title of the pedigree
     * @param Notes of the pedigree
     * @param jsonData, the text file containing json representation with the pedigree data
     * @param userID, the ID of the user that is uploading a file
     * @throws Exception if unable to insert into database
     */
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

    public void SaveToDB(String title, String notes, String jsonData, int userID){
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
        Date date = new Date();
        try {
            String text = Files.readString(Paths.get(jsonData));
            source.insertPedigree(title, formatter.format(date), notes, text, userID);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
