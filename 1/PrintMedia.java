package v1;
public class PrintMedia extends MassMedia {
    private int circulation;
    private String publicationType;

    public PrintMedia() {
        super();
        this.circulation = 1000;
        this.publicationType = "Газета";
    }

    public PrintMedia(String name, int audienceSize, String language, int circulation, String publicationType) {
        super(name, audienceSize, language);
        this.circulation = circulation;
        this.publicationType = publicationType;
    }

    public int getCirculation() {
        return circulation;
    }

    public void setCirculation(int circulation) {
        this.circulation = circulation;
    }

    public String getPublicationType() {
        return publicationType;
    }

    public void setPublicationType(String publicationType) {
        this.publicationType = publicationType;
    }

    @Override
    public void disseminateInformation() {
        System.out.println("Друк інформації у виданні '" + getName() + "' (Тираж: " + circulation + ").");
    }

    @Override
    public String toString() {
        return "[Друковане видання] " + super.toString() + ", Тип: " + publicationType;
    }
}