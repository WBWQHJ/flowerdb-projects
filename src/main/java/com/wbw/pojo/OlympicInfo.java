package com.wbw.pojo;



import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class OlympicInfo {
    private int id;

    @Override
    public String toString() {
        return "OlympicInfo{" +
                "id=" + id +
                ", year=" + year +
                ", organizer='" + organizer + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getYear() {
        return year;
    }

    public void setYear(Date year) {
        this.year = year;
    }

    public String getOrganizer() {
        return organizer;
    }

    public void setOrganizer(String organizer) {
        this.organizer = organizer;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
@DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date year;
    private String organizer;
    private String address;
}
