package model;

public class Job {

    private String title;
    private String companyName;
    private String location;
    private int views;

    public Job(String title, String companyName, String location, int views) {
        this.title = title;
        this.companyName = companyName;
        this.location = location;
        this.views = views;
    }

    public String getTitle() {
        return title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getLocation() {
        return location;
    }

    public int getViews() {
        return views;
    }
}