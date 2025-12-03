package br.com.nandodev.models;

public class Songs extends Audio {
    private String album;
    private String artist;
    private String gender;

    public Songs (String album, String artist, String gender) {
        this.album = album;
        this.artist = artist;
        this.gender = gender;
    }

    public String getAlbum() {
        return album;
    }

    public String getArtist() {
        return artist;
    }

    public String getGender() {
        return gender;
    }

    @Override
    public int getClassification() {
        if (getTotalReproductions() >= 800) return 10;
        else if (getTotalReproductions() >= 600) return 9;
        else if (getTotalReproductions() >= 450) return 8;
        else if (getTotalReproductions() >= 250) return 7;
        else if (getTotalReproductions() >= 150) return 6;
        else return 5;
    }
}
