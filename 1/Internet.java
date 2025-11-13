package v1;
public class Internet extends MassMedia {
    private String websiteUrl;
    private boolean isNewsAggregator;

    public Internet() {
        super();
        this.websiteUrl = "example.com";
        this.isNewsAggregator = false;
    }

    public Internet(String name, int audienceSize, String language, String websiteUrl, boolean isNewsAggregator) {
        super(name, audienceSize, language);
        this.websiteUrl = websiteUrl;
        this.isNewsAggregator = isNewsAggregator;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    public boolean isNewsAggregator() {
        return isNewsAggregator;
    }

    public void setNewsAggregator(boolean newsAggregator) {
        isNewsAggregator = newsAggregator;
    }

    @Override
    public void disseminateInformation() {
        System.out.println("Публікація інформації на сайті '" + getName() + "' (" + websiteUrl + ").");
    }

    @Override
    public String toString() {
        return "[Інтернет] " + super.toString() + ", URL: " + websiteUrl;
    }
}
