package com.wbw.pojo;

public class Goodtype {
    private  int tID;
    private  String tName;

    public Goodtype() {
    }

    public Goodtype(int tID, String tName) {
        this.tID = tID;
        this.tName = tName;
    }

    @Override
    public String toString() {
        return "Goodtype{" +
                "tID=" + tID +
                ", tName='" + tName + '\'' +
                '}';
    }

    public int gettID() {
        return tID;
    }

    public void settID(int tID) {
        this.tID = tID;
    }

    public String gettName() {
        return tName;
    }

    public void settName(String tName) {
        this.tName = tName;
    }
}
