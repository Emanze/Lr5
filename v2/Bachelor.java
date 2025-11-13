package v2;

public class Bachelor extends Student {
    
    private static final double BACHELOR_MIN_SCHOLARSHIP = 1500.0;

    public Bachelor(String lastName, String firstName, String group, int studyYear, double ratingScore) {

        super(lastName, firstName, group, studyYear, BACHELOR_MIN_SCHOLARSHIP, ratingScore);
    }
 
}