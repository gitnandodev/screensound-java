package br.com.nandodev.models;

public class PodCasts extends Audio {
    private String host;
    private String description;

    public PodCasts (String host, String description) {
        this.host = host;
        this.description = description;
    }

    public String getHost() {
        return host;
    }

    public String getDescription() {
        return description;
    }

}
