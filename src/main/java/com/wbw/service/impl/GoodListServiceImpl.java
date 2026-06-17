package com.wbw.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.wbw.mapper.GoodListMapper;
import com.wbw.pojo.Good;
import com.wbw.pojo.PageResult;
import com.wbw.service.GoodListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
@Service
public class GoodListServiceImpl implements GoodListService {
    @Autowired
    private GoodListMapper goodListMapper;
    @Override
    public List<Good> AllGood(int id) {

     return   this.goodListMapper.AllGood(id);
    }
    @Override
    public PageResult SelectAllList(Integer pageNum,Integer pageSize,int id){
        PageHelper.startPage(pageNum,pageSize);
        Page<Good> page = this.goodListMapper.SelectAllList(id);
//记录总数和数据集
        PageResult result = new PageResult(page.getTotal(),page.getResult());
        result.setPages(page.getPages());
        result.setTid(String.valueOf(id));
        result.setPageNum(pageNum);
        return  result;
    }


    @Override
    public List<Good> GoodDetails(int id) {
        return this.goodListMapper.GoodDetails(id);
    }

    @Override
    public List<Good> SelectOne(String gdName) {
        return this.goodListMapper.SelectOne(gdName);
    }

    @Override
    public List<Good> NewGood() {
        return this.goodListMapper.NewGood();
    }

    @Override
    public void updateQuantityAndSaleQty(int gID, int scNum) {
        this.goodListMapper.updateQuantityAndSaleQty(gID,scNum);
    }

    @Override
    public List<Good> SelectGood() {
        return this.goodListMapper.SelectGood();
    }

    @Override
    public void InsertGood(Good good) {
        this.goodListMapper.InsertGood(good);
    }

    @Override
    public String MAXGOODCode() {
        return this.goodListMapper.MAXGOODCode();
    }

    @Override
    public void DeleteGood(int gdID) {
        this.goodListMapper.DeleteGood(gdID);
    }

    @Override
    public void updateGood(Good good) {
         this.goodListMapper.updateGood(good);
    }

    @Override
    public List<Good> searchGoods(Integer tid, String gdName) {
        return this.goodListMapper.searchGoods(tid, gdName);

    }

    @Override
    public Good GoodDetail(int id) {
        return this.goodListMapper.GoodDetail(id);
    }


}
