package v2;

public class StudentTest {

    public static void main(String[] args) {
        
        System.out.println("--- Розрахунок стипендій (Проект 'Студенти') ---");

        // 1. Створити масив типу Student
        Student[] students = {
            // Бакалаври
            new Bachelor("Петренко", "Іван", "КН-21", 2, 55.0),    // 0-60 -> 1500.00
            new Bachelor("Сидоренко", "Ольга", "ФЛ-11", 1, 72.0),  // 61-74 -> 1500 + 20% = 1800.00
            
            // Магістри
            new Master("Ковальчук", "Назар", "МГ-51", 5, 85.0, false, true), // Немає робіт -> 75-89 -> 1800 + 35% = 2430.00
            new Master("Шевченко", "Тарас", "МГ-52", 5, 85.0, true, true),  // Є роботи -> 85*1.1 = 93.5 -> 90-100 -> 1800 + 50% = 2700.00
            
            // Аспіранти (Aspirant)
            new Aspirant("Ткаченко", "Марія", "АС-11", 1, 95.0, true, true) // Є роботи -> 95*1.1 = 104.5 ( > 100, буде 100) -> 1800 + 50% = 3300.00
        };

        // 2. Викликати метод getScholarship() для кожного
        for (Student s : students) {
            double scholarship = s.getScholarship();
            
            // 3. Вивести результати
            System.out.printf(
                "Студент: %-25s | Тип: %-10s | Рейтинг: %.1f | Стипендія: %.2f грн%n",
                s.toString(),                // Об'єкт (Прізвище, Ім'я...)
                s.getClass().getSimpleName(),// Назва класу (Bachelor, Master...)
                s.getEffectiveRating(),      // Ефективний рейтинг
                scholarship                  // Сума стипендії
            );
        }
    }
}