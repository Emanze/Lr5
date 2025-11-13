package v2;

public class Aspirant extends Student {

    // Унікальна мінімальна стипендія для аспірантів
    private static final double ASPIRANT_MIN_SCHOLARSHIP = 2200.0;
    
    // Додаткові поля
    private boolean hasScientificPapers;
    private boolean isBudgetPlace;

    public Aspirant(String lastName, String firstName, String group, int studyYear, double ratingScore, 
                    boolean hasScientificPapers, boolean isBudgetPlace) {
        
        super(lastName, firstName, group, studyYear, ASPIRANT_MIN_SCHOLARSHIP, ratingScore);
        this.hasScientificPapers = hasScientificPapers;
        this.isBudgetPlace = isBudgetPlace;
    }

    @Override
    public double getEffectiveRating() {
        if (this.hasScientificPapers) {
            double boostedRating = this.ratingScore * 1.10;
            return Math.min(boostedRating, 100.0);
        } else {
            return this.ratingScore;
        }
    }
}
