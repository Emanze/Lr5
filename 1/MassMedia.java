package v1;
public abstract class MassMedia {
    private String name;
    private int audienceSize;
    private String language;

    public MassMedia() {
        this.name = "Невідомо";
        this.audienceSize = 0;
        this.language = "n/a";
    }

    public MassMedia(String name, int audienceSize, String language) {
        this.name = name;
        this.audienceSize = audienceSize;
        this.language = language;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAudienceSize() {
        return audienceSize;
    }

    public void setAudienceSize(int audienceSize) {
        if (audienceSize >= 0) {
            this.audienceSize = audienceSize;
        } else {
            this.audienceSize = 0;
        }
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public abstract void disseminateInformation();

    @Override
    public String toString() {
        return "Назва: " + name + ", Аудиторія: " + audienceSize;
    }
}