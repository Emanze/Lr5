package v1;
public class MediaTest {
    public static void main(String[] args) {

        System.out.println("--- Створення об'єктів ---");

        Television tv = new Television("Інтер", 1500000, "Українська", "Подробиці", true);
        PrintMedia paper = new PrintMedia("Kyiv Post", 50000, "Англійська", 30000, "Газета");
        Internet site = new Internet("Google News", 100000000, "Багатомовний", "news.google.com", true);
        
        System.out.println(tv.toString());
        System.out.println(paper.toString());
        System.out.println(site.toString());

        System.out.println("\n--- Тестування set/get ---");
        paper.setName("The Guardian");
        paper.setCirculation(75000);
        System.out.println("Змінене видання: " + paper.getName() + ", Тираж: " + paper.getCirculation());

        System.out.println("\n--- Тестування поліморфізму (метод розповсюдження) ---");

        MassMedia media1 = tv;
        MassMedia media2 = paper;
        MassMedia media3 = site;

        media1.disseminateInformation();
        media2.disseminateInformation();
        media3.disseminateInformation();
    }
}