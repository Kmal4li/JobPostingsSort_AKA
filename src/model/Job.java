package model;

public class Job {
    private String title;
    private String companyName;
    private int views;

    public Job(String title, String companyName, int views) {
        this.title = title;
        this.companyName = companyName;
        this.views = views;
    }

    public String getTitle() {
        return title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public int getViews() {
        return views;
    }
}
