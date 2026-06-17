package com.wbw.service.impl;

import com.wbw.mapper.ScarMapper;
import com.wbw.pojo.FScar;
import com.wbw.pojo.Scar;
import com.wbw.service.ScarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScarServiceImpl  implements ScarService {

    @Autowired
    private ScarMapper scarMapper;


    @Override
    public void InsertGood(FScar fScar) {
        this.scarMapper.InsertGood(fScar);
    }

    @Override
    public List<Scar> SelectScar(int uID) {
        return this.scarMapper.SelectScar(uID);
    }

    @Override
    public void deleteScar(int scID) {
        this.scarMapper.deleteScar(scID);
    }

    @Override
    public void deleteCartByUserAndGoods(int uID, int gdID) {
        this.scarMapper.deleteCartByUserAndGoods(uID,gdID);
    }

    @Override
    public List<Scar> selectScarByIds(List<Integer> scidList, Integer userId) {
        return scarMapper.selectScarByIds(scidList, userId);
    }

    @Override
    public void updateScNum(int scID, int scNum, int uID) {
        scarMapper.updateScNum(scID, scNum, uID);
    }

    @Override
    public Integer getGoodIdByScId(int scID, int uID) {
        return scarMapper.selectGoodIdByScId(scID, uID);
    }
}
