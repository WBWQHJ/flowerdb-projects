package com.wbw.pojo;

import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

public class Orders {

    private int oID;
    private int uID;
    private String oCode;
    private Date oTime;
    private double oTotal;
    private int oStatus;

    // 新增：收货地址ID，关联 user_address.id
    private Integer addressId;

    // 原有的全参构造（不含 addressId），保持兼容
    public Orders(int oID, int uID, String oCode, Date oTime, double oTotal, int oStatus) {
        this.oID = oID;
        this.uID = uID;
        this.oCode = oCode;
        this.oTime = oTime;
        this.oTotal = oTotal;
        this.oStatus = oStatus;
    }

    // 新增全参构造（含 addressId），方便测试
    public Orders(int oID, int uID, String oCode, Date oTime, double oTotal, int oStatus, Integer addressId) {
        this.oID = oID;
        this.uID = uID;
        this.oCode = oCode;
        this.oTime = oTime;
        this.oTotal = oTotal;
        this.oStatus = oStatus;
        this.addressId = addressId;
    }

    // 无参构造（必须保留，MyBatis 需要）
    public Orders() {
    }

    @Override
    public String toString() {
        return "Orders{" +
                "oID=" + oID +
                ", uID=" + uID +
                ", oCode='" + oCode + '\'' +
                ", oTime='" + oTime + '\'' +
                ", oTotal=" + oTotal +
                ", oStatus=" + oStatus +
                ", addressId=" + addressId +
                '}';
    }

    // ----- getter / setter -----
    public int getoID() {
        return oID;
    }

    public void setoID(int oID) {
        this.oID = oID;
    }

    public int getuID() {
        return uID;
    }

    public void setuID(int uID) {
        this.uID = uID;
    }

    public String getoCode() {
        return oCode;
    }

    public void setoCode(String oCode) {
        this.oCode = oCode;
    }

    public Date getoTime() {
        return oTime;
    }

    public void setoTime(Date oTime) {
        this.oTime = oTime;
    }

    public double getoTotal() {
        return oTotal;
    }

    public void setoTotal(double oTotal) {
        this.oTotal = oTotal;
    }

    public int getoStatus() {
        return oStatus;
    }

    public void setoStatus(int oStatus) {
        this.oStatus = oStatus;
    }

    public Integer getAddressId() {
        return addressId;
    }

    public void setAddressId(Integer addressId) {
        this.addressId = addressId;
    }
}