public class Doctor {
    
    boolean worksAtHospital;

    void treatPatient() {
        // perform a checkup
    }
}

public class FamilyDoctor extends Doctor {

    // worksAtHospital is inherited.
    boolean makesHouseCalls;

    // void treatPatient() is inherited.
    void giveAdvice() {
        // give homespun advice
    }
}

public class Surgeon extends Doctor {

    @Override
    void treatPatient() {
        //perform surgery
    }

    void makeIncision() {
        // make incision 
    }
}