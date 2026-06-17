package com.wbw.pojo;

import java.io.Serializable;
import java.util.List;

public class PageResult implements Serializable {
    private Long total;
    //返回的数据集
    private List rows;
    private  String tid;

    public String getTid() {
        return tid;
    }

    public void setTid(String tid) {
        this.tid = tid;
    }

    private int pageNum;

    public int getPageNum() {
        return pageNum;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public PageResult(Long total, List rows, int pages) {
        this.total = total;
        this.rows = rows;
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    private int  pages;

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public List getRows() {
        return rows;
    }

    public void setRows(List rows) {
        this.rows = rows;
    }

    public PageResult(long total, List rows){
        super();
        this.total=total;
        this.rows=rows;
    }
}
