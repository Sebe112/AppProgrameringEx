package com.example.myapplication;

import java.io.Serializable;

/**
 * Model-klasse der repræsenterer en begivenhed i foreningen.
 */
public class Event implements Serializable {
    private String name;
    private String date;
    private String shortDescription;
    private String fullDescription;
    private String websiteUrl;
    private int imageResourceId;
    private boolean isSignedUp;

    // Konstruktør til at oprette en begivenhed med alle nødvendige data
    public Event(String name, String date, String shortDescription, String fullDescription, String websiteUrl, int imageResourceId) {
        this.name = name;
        this.date = date;
        this.shortDescription = shortDescription;
        this.fullDescription = fullDescription;
        this.websiteUrl = websiteUrl;
        this.imageResourceId = imageResourceId;
        this.isSignedUp = false;
    }

    public String getName() { return name; }
    public String getDate() { return date; }
    public String getShortDescription() { return shortDescription; }
    public String getFullDescription() { return fullDescription; }
    public String getWebsiteUrl() { return websiteUrl; }
    public int getImageResourceId() { return imageResourceId; }
    
    // Henter status for om brugeren er tilmeldt
    public boolean isSignedUp() { return isSignedUp; }

    // Opdaterer status for tilmelding
    public void setSignedUp(boolean signedUp) { isSignedUp = signedUp; }
}
