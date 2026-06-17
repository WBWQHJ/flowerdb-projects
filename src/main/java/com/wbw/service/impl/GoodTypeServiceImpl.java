package com.wbw.service.impl;


import com.wbw.mapper.GoodTypeMapper;
import com.wbw.pojo.Goodtype;
import com.wbw.service.GoodTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class GoodTypeServiceImpl implements GoodTypeService {
    @Autowired
    private GoodTypeMapper goodTypeMapper;

    @Override
    public List<Goodtype> SelectGoodType() {
       return this.goodTypeMapper.SelectGoodType();
    }
}
