package com.wbw.mapper;

import com.wbw.pojo.FScar;
import com.wbw.pojo.Scar;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ScarMapper {
    public void  InsertGood(FScar fScar);

    public List<Scar> SelectScar(int uID);

    public void deleteScar(int scID);
    void deleteCartByUserAndGoods(@Param("uID") int uID, @Param("gdID") int gdID);
    List<Scar> selectScarByIds(@Param("scidList") List<Integer> scidList, @Param("userId") Integer userId);

    void updateScNum(@Param("scID") int scID, @Param("scNum") int scNum, @Param("uID") int uID);
    Integer selectGoodIdByScId(@Param("scID") int scID, @Param("uID") int uID);
}
