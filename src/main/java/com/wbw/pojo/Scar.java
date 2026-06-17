package com.wbw.pojo;

import java.util.Date;

public class Scar {
    private int scID;      // 购物车ID（主键）
    private int uID;       // 用户ID
    private int gdID;      // 商品ID
    private String gdName; // 商品名称
    private String gdImage;// 商品图片
    private double gdPrice;// 商品单价
    private int scNum;     // 购买数量
    private Date scTime;   // 加入购物车时间

    // 无参构造
    public Scar() {
    }

    // 全参构造
    public Scar(int scID, int uID, int gdID, String gdName, String gdImage, double gdPrice, int scNum, Date scTime) {
        this.scID = scID;
        this.uID = uID;
        this.gdID = gdID;
        this.gdName = gdName;
        this.gdImage = gdImage;
        this.gdPrice = gdPrice;
        this.scNum = scNum;
        this.scTime = scTime;
    }

    // toString
    @Override
    public String toString() {
        return "Scar{" +
                "scID=" + scID +
                ", uID=" + uID +
                ", gdID=" + gdID +
                ", gdName='" + gdName + '\'' +
                ", gdImage='" + gdImage + '\'' +
                ", gdPrice=" + gdPrice +
                ", scNum=" + scNum +
                ", scTime=" + scTime +
                '}';
    }

    // getter & setter
    public int getScID() {
        return scID;
    }

    public void setScID(int scID) {
        this.scID = scID;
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

    public String getGdName() {
        return gdName;
    }

    public void setGdName(String gdName) {
        this.gdName = gdName;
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

    public int getScNum() {
        return scNum;
    }

    public void setScNum(int scNum) {
        this.scNum = scNum;
    }

    public Date getScTime() {
        return scTime;
    }

    public void setScTime(Date scTime) {
        this.scTime = scTime;
    }
}