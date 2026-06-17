package com.wbw.pojo;

public class Good {
    private  int gdID;
    private int tID;
    private  String gdCode;
    private  String gdName;
    private  double gdPrice;
    private  int gdQuantity;
    private  int gdSaleQty;
    private  String gdCity;
    private  String  gdImage;

    @Override
    public String toString() {
        return "Good{" +
                "gdID=" + gdID +
                ", tID=" + tID +
                ", gdCode=" + gdCode +
                ", gdName='" + gdName + '\'' +
                ", gdPrice=" + gdPrice +
                ", gdQuantity=" + gdQuantity +
                ", gdSaleQty=" + gdSaleQty +
                ", gdCity='" + gdCity + '\'' +
                ", gdImage='" + gdImage + '\'' +
                ", gdInfo='" + gdInfo + '\'' +
                ", gdAddTime='" + gdAddTime + '\'' +
                ", gdStatus=" + gdStatus +
                '}';
    }

    public Good() {
    }

    private  String gdInfo;
  private String gdAddTime;
    private  char gdStatus;

    public Good(int gdID, int tID, String gdCode, String gdName, double gdPrice, int gdQuantity, int gdSaleQty, String gdCity, String gdImage, String gdInfo, String gdAddTime, char gdStatus) {
        this.gdID = gdID;
        this.tID = tID;
        this.gdCode = gdCode;
        this.gdName = gdName;
        this.gdPrice = gdPrice;
        this.gdQuantity = gdQuantity;
        this.gdSaleQty = gdSaleQty;
        this.gdCity = gdCity;
        this.gdImage = gdImage;
        this.gdInfo = gdInfo;
        this.gdAddTime = gdAddTime;
        this.gdStatus = gdStatus;
    }

    public int getGdID() {
        return gdID;
    }

    public void setGdID(int gdID) {
        this.gdID = gdID;
    }

    public int gettID() {
        return tID;
    }

    public void settID(int tID) {
        this.tID = tID;
    }

    public String getGdCode() {
        return gdCode;
    }

    public void setGdCode(String gdCode) {
        this.gdCode = gdCode;
    }

    public String getGdName() {
        return gdName;
    }

    public void setGdName(String gdName) {
        this.gdName = gdName;
    }

    public double getGdPrice() {
        return gdPrice;
    }

    public void setGdPrice(double gdPrice) {
        this.gdPrice = gdPrice;
    }

    public int getGdQuantity() {
        return gdQuantity;
    }

    public void setGdQuantity(int gdQuantity) {
        this.gdQuantity = gdQuantity;
    }

    public int getGdSaleQty() {
        return gdSaleQty;
    }

    public void setGdSaleQty(int gdSaleQty) {
        this.gdSaleQty = gdSaleQty;
    }

    public String getGdCity() {
        return gdCity;
    }

    public void setGdCity(String gdCity) {
        this.gdCity = gdCity;
    }

    public String getGdImage() {
        return gdImage;
    }

    public void setGdImage(String gdImage) {
        this.gdImage = gdImage;
    }

    public String getGdInfo() {
        return gdInfo;
    }

    public void setGdInfo(String gdInfo) {
        this.gdInfo = gdInfo;
    }

    public String getGdAddTime() {
        return gdAddTime;
    }

    public void setGdAddTime(String gdAddTime) {
        this.gdAddTime = gdAddTime;
    }

    public char getGdStatus() {
        return gdStatus;
    }

    public void setGdStatus(char gdStatus) {
        this.gdStatus = gdStatus;
    }
}
