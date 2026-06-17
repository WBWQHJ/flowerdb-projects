package com.wbw.service;

import com.github.pagehelper.Page;
import com.wbw.pojo.Good;
import com.wbw.pojo.PageResult;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface GoodListService {
    public List<Good> AllGood(int id);
    public PageResult SelectAllList(Integer pageNum, Integer pageSize, int id);

    public Good GoodDetail(int id);
    public List<Good> GoodDetails(int id);
    public List<Good> SelectOne(String gdName);

    public List<Good> NewGood();

    public void updateQuantityAndSaleQty(@Param("gID") int gID, @Param("scNum") int scNum);
    public List<Good> SelectGood();

    public void InsertGood(Good good);
    public String MAXGOODCode();

    public void DeleteGood(int gdID);

    public void updateGood(Good good);
    //查询商品类别，与模糊查询商品
    List<Good> searchGoods(Integer tid, String gdName);
}
