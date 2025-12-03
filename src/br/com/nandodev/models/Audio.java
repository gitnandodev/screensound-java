package br.com.nandodev.models;

public class Audio {
    private String title;
    private int durationInSeconds;
    private int totalReproductions;
    private int likes;
    private int classification;
    private double stars;

    public String getTitle() {
        return title;
    }

    public int getDurationInSeconds() {
        return durationInSeconds;
    }

    public int getTotalReproductions() {
        return totalReproductions;
    }

    public int getLikes() {
        return likes;
    }

    public void like() {
        this.likes++;
    }

    public void reproduce(Audio a) {
        this.totalReproductions++;
    }

    public double stars() {
        return (double) this.classification / 2;
    }

    public int getClassification() {
        if (likes >= 800) return 10;
        else if (likes >= 600) return 9;
        else if (likes >= 450) return 8;
        else if (likes >= 250) return 7;
        else if (likes >= 150) return 6;
        else return 5;
    }
}
