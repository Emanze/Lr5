package v1;
public class Television extends MassMedia {
    private String mainShow;
    private boolean isDigital;

    public Television() {
        super();
        this.mainShow = "Новини";
        this.isDigital = true;
    }

    public Television(String name, int audienceSize, String language, String mainShow, boolean isDigital) {
        super(name, audienceSize, language);
        this.mainShow = mainShow;
        this.isDigital = isDigital;
    }

    public String getMainShow() {
        return mainShow;
    }

    public void setMainShow(String mainShow) {
        this.mainShow = mainShow;
    }

    public boolean isDigital() {
        return isDigital;
    }

    public void setDigital(boolean digital) {
        isDigital = digital;
    }

    @Override
    public void disseminateInformation() {
        System.out.println("Трансляція інформації на телеканалі '" + getName() + "'.");
    }

    @Override
    public String toString() {
        return "[Телебачення] " + super.toString() + ", Головне шоу: " + mainShow;
    }
}