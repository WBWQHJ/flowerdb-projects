package com.wbw.mapper;

import com.github.pagehelper.Page;
import com.wbw.pojo.Good;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface GoodListMapper {
    public List<Good> AllGood(int id);
    public Page<Good> SelectAllList(int id);

    public  List<Good> GoodDetails(int id);

    public Good GoodDetail(int id);

    public List<Good> SelectOne(String gdName);

    public List<Good> NewGood();

    public void updateQuantityAndSaleQty(@Param("gID") int gID, @Param("scNum") int scNum);

    public List<Good> SelectGood();

    public void InsertGood(Good good);

    public String MAXGOODCode();

    public void DeleteGood(int gdID);

    public void updateGood(Good good);

    List<Good> searchGoods(
            @Param("tid") Integer tid,
            @Param("gdName") String gdName);
}
