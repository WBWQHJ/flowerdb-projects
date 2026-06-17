package com.wbw.pojo;

public class FScar {
    private int uID;
    private int gdID;
    private String gdImage;
    private double gdPrice;
    private String gdName;

    @Override
    public String toString() {
        return "FScar{" +
                "uID=" + uID +
                ", gdID=" + gdID +
                ", gdImage='" + gdImage + '\'' +
                ", gdPrice=" + gdPrice +
                ", gdName='" + gdName + '\'' +
                '}';
    }

    public FScar(int uID, int gdID,String gdName,String gdImage, double gdPrice) {
        this.uID = uID;
        this.gdID = gdID;
        this.gdName = gdName;
        this.gdImage = gdImage;
        this.gdPrice = gdPrice;

    }

    public FScar() {
    }

    public int getuID() {
        return uID;
    }

    public void setuID(int uID) {
        this.uID = uID;
    }

    public int getGdID() {
        return gdID;
    }

    public void setGdID(int gdID) {
        this.gdID = gdID;
    }

    public String getGdImage() {
        return gdImage;
    }

    public void setGdImage(String gdImage) {
        this.gdImage = gdImage;
    }

    public double getGdPrice() {
        return gdPrice;
    }

    public void setGdPrice(double gdPrice) {
        this.gdPrice = gdPrice;
    }

    public String getGdName() {
        return gdName;
    }

    public void setGdName(String gdName) {
        this.gdName = gdName;
    }
}