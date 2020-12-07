package nl.bioinf.pedigreetracker.models;

import java.util.ArrayList;
import java.util.List;

public class InstanceMaker {
    // This is all for testing purposes!
    public static List<IndividualMaker> getAllIndividuals() {
        List<IndividualMaker> indiList = new ArrayList<>();
        IndividualMaker personOne = new IndividualMaker('A', "Dennis", "Scheper",
                true, true, true, "None", "None", "A-B");
        IndividualMaker personTwo = new IndividualMaker('B', "Sophie", "Test",
                false, false, false, "None", "None", "A-B");
        IndividualMaker personThree = new IndividualMaker('C', "Roy", "Test",
                true, false, false, "Dennis", "Sophie", "A-B--C");
        IndividualMaker personFour = new IndividualMaker('D', "Damian", "Test",
                true, false, false, "Dennis", "Sophie", "A-B--C--D");
        indiList.add(personOne);
        indiList.add(personTwo);
        indiList.add(personThree);
        indiList.add(personFour);
        return indiList;
    }

}
