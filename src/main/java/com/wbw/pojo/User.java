package com.wbw.pojo;

import java.util.Date;

public class User {
    private int uID;

    @Override
    public String toString() {
        return "User{" +
                "uID=" + uID +
                ", uNumber='" + uNumber + '\'' +
                ", uPwd='" + uPwd + '\'' +
                ", uName='" + uName + '\'' +
                ", uSex='" + uSex + '\'' +
                ", uBirth='" + uBirth + '\'' +
                ", uPhone='" + uPhone + '\'' +
                ", uEmail='" + uEmail + '\'' +
                ", uQQ='" + uQQ + '\'' +
                ", uWechat='" + uWechat + '\'' +
                ", uImage='" + uImage + '\'' +
                ", uCredit='" + uCredit + '\'' +
                ", uIdentity='" + uIdentity + '\'' +
                ", uRegTime=" + uRegTime +
                ", aLastLogin='" + aLastLogin + '\'' +
                '}';
    }

    private  String uNumber;//账号
    private  String uPwd;
    private  String uName;
    private  String uSex;

    public User() {
    }

    public User(int uID, String uNumber, String uPwd, String uName, String uSex, String uBirth, String uPhone, String uEmail, String uQQ, String uWechat, String uImage, String uCredit, String uIdentity, Date uRegTime, String aLastLogin) {
        this.uID = uID;
        this.uNumber = uNumber;
        this.uPwd = uPwd;
        this.uName = uName;
        this.uSex = uSex;
        this.uBirth = uBirth;
        this.uPhone = uPhone;
        this.uEmail = uEmail;
        this.uQQ = uQQ;
        this.uWechat = uWechat;
        this.uImage = uImage;
        this.uCredit = uCredit;
        this.uIdentity = uIdentity;
        this.uRegTime = uRegTime;
        this.aLastLogin = aLastLogin;
    }

    public int getuID() {
        return uID;
    }

    public void setuID(int uID) {
        this.uID = uID;
    }

    public String getuNumber() {
        return uNumber;
    }

    public void setuNumber(String uNumber) {
        this.uNumber = uNumber;
    }

    public String getuPwd() {
        return uPwd;
    }

    public void setuPwd(String uPwd) {
        this.uPwd = uPwd;
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getuSex() {
        return uSex;
    }

    public void setuSex(String uSex) {
        this.uSex = uSex;
    }

    public String getuBirth() {
        return uBirth;
    }

    public void setuBirth(String uBirth) {
        this.uBirth = uBirth;
    }

    public String getuPhone() {
        return uPhone;
    }

    public void setuPhone(String uPhone) {
        this.uPhone = uPhone;
    }

    public String getuEmail() {
        return uEmail;
    }

    public void setuEmail(String uEmail) {
        this.uEmail = uEmail;
    }

    public String getuQQ() {
        return uQQ;
    }

    public void setuQQ(String uQQ) {
        this.uQQ = uQQ;
    }

    public String getuWechat() {
        return uWechat;
    }

    public void setuWechat(String uWechat) {
        this.uWechat = uWechat;
    }

    public String getuImage() {
        return uImage;
    }

    public void setuImage(String uImage) {
        this.uImage = uImage;
    }

    public String getuCredit() {
        return uCredit;
    }

    public void setuCredit(String uCredit) {
        this.uCredit = uCredit;
    }

    public String getuIdentity() {
        return uIdentity;
    }

    public void setuIdentity(String uIdentity) {
        this.uIdentity = uIdentity;
    }

    public Date getuRegTime() {
        return uRegTime;
    }

    public void setuRegTime(Date uRegTime) {
        this.uRegTime = uRegTime;
    }

    public String getaLastLogin() {
        return aLastLogin;
    }

    public void setaLastLogin(String aLastLogin) {
        this.aLastLogin = aLastLogin;
    }

    private  String  uBirth;
    private  String uPhone;
    private String uEmail;
    private String  uQQ  ;
    private String    uWechat;
    private String   uImage ;
    private String   uCredit ;
    private String  uIdentity  ;
    private Date uRegTime  ;//注册时间
    private String  aLastLogin  ;//最后登入时间

}
