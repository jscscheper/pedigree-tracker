/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.service;

import nl.bioinf.pedigreetracker.models.Pedigree;

import java.util.ArrayList;
import java.util.List;

public class PedigreeFetcher {
    public List<Pedigree> convertToJson(List<String[]> databaseData) {
        List<Pedigree> data = new ArrayList<>();
        for (String[] fields : databaseData) {
            Pedigree pedigreeData = new Pedigree(
                    Integer.parseInt(fields[0]),
                    fields[1],
                    fields[2],
                    fields[3],
                    fields[4],
                    fields[5]);
            data.add(pedigreeData);
        }
        return data;
    }
}
