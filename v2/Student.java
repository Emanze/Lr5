package v2;

public abstract class Student {
    // 6 полів, спільних для всіх
    protected String lastName;
    protected String firstName;
    protected String group;
    protected int studyYear;
    protected double minScholarship;
    protected double ratingScore;

    public Student(String lastName, String firstName, String group, int studyYear, double minScholarship, double ratingScore) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.group = group;
        this.studyYear = studyYear;
        this.minScholarship = minScholarship;
        this.ratingScore = ratingScore;
    }

    // --- Getters / Setters ---
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
   
    public double getEffectiveRating() {
        return this.ratingScore;
    }

    public double getScholarship() {
        double rating = getEffectiveRating(); // Використовуємо ефективний рейтинг
        double scholarship;

        if (rating >= 90 && rating <= 100) {
            scholarship = minScholarship + (minScholarship * 0.50); // +50%
        } else if (rating >= 75) { // 75-89
            scholarship = minScholarship + (minScholarship * 0.35); // +35%
        } else if (rating >= 61) { // 61-74
            scholarship = minScholarship + (minScholarship * 0.20); // +20%
        } else { // 0-60
            scholarship = minScholarship; // Тільки мінімальна
        }
        
        return scholarship;
    }

    // Допоміжний метод для виведення
    @Override
    public String toString() {
        return String.format("%s %s, група %s", lastName, firstName, group);
    }
}
