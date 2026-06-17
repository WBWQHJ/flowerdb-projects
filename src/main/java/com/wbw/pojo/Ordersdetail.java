package com.wbw.pojo;

import java.util.Date;

public class Ordersdetail {
    private int odID;
    private int oID;
    private int  gdID;
    private int gdNum;
    private  String dEvaluation;
    private Date odTime;

    public Ordersdetail() {
    }

    public Ordersdetail(int odID, int oID, int gdID, int gdNum, String dEvaluation, Date odTime) {
        this.odID = odID;
        this.oID = oID;
        this.gdID = gdID;
        this.gdNum = gdNum;
        this.dEvaluation = dEvaluation;
        this.odTime = odTime;
    }

    @Override
    public String toString() {
        return "OrdersdetailMapper.xml{" +
                "odID=" + odID +
                ", oID=" + oID +
                ", gdID=" + gdID +
                ", gdNum=" + gdNum +
                ", dEvaluation='" + dEvaluation + '\'' +
                ", odTime=" + odTime +
                '}';
    }

    public int getOdID() {
        return odID;
    }

    public void setOdID(int odID) {
        this.odID = odID;
    }

    public int getoID() {
        return oID;
    }

    public void setoID(int oID) {
        this.oID = oID;
    }

    public int getGdID() {
        return gdID;
    }

    public void setGdID(int gdID) {
        this.gdID = gdID;
    }

    public int getGdNum() {
        return gdNum;
    }

    public void setGdNum(int gdNum) {
        this.gdNum = gdNum;
    }

    public String getdEvaluation() {
        return dEvaluation;
    }

    public void setdEvaluation(String dEvaluation) {
        this.dEvaluation = dEvaluation;
    }

    public Date getOdTime() {
        return odTime;
    }

    public void setOdTime(Date odTime) {
        this.odTime = odTime;
    }
}
