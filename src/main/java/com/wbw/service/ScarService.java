package com.wbw.service;

import com.wbw.pojo.FScar;
import com.wbw.pojo.Scar;

import java.util.List;

public interface ScarService {
   public void  InsertGood(FScar fScar);

   public List<Scar> SelectScar(int uID);
   //单个删除
   public void deleteScar(int scID);
  public void deleteCartByUserAndGoods(int uID, int gdID);
    List<Scar> selectScarByIds(List<Integer> scidList, Integer userId);
    void updateScNum(int scID, int scNum, int uID);
//查询购物车的购物车的商品ID
    Integer getGoodIdByScId(int scID, int uID);

}
