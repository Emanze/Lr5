package v2;

public class Master extends Student {
    
    // Унікальна мінімальна стипендія для магістрів
    private static final double MASTER_MIN_SCHOLARSHIP = 1800.0;

    // Додаткові поля, як вимагає завдання
    private boolean hasScientificPapers;
    private boolean isBudgetPlace;

    public Master(String lastName, String firstName, String group, int studyYear, double ratingScore, 
                  boolean hasScientificPapers, boolean isBudgetPlace) {
        
        super(lastName, firstName, group, studyYear, MASTER_MIN_SCHOLARSHIP, ratingScore);
        this.hasScientificPapers = hasScientificPapers;
        this.isBudgetPlace = isBudgetPlace;
    }

    @Override
    public double getEffectiveRating() {
        if (this.hasScientificPapers) {
            // "підвищити ... на 10%" -> рейтинг * 1.10
            double boostedRating = this.ratingScore * 1.10;
            // Переконуємось, що бонусний рейтинг не перевищує 100
            return Math.min(boostedRating, 100.0);
        } else {
            // Якщо робіт немає, повертаємо звичайний рейтинг
            return this.ratingScore;
        }
    }
}
