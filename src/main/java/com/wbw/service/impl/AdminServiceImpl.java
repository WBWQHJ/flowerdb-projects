package com.wbw.service.impl;

import com.wbw.mapper.AdminMapper;
import com.wbw.pojo.Admin;
import com.wbw.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminMapper adminMapper;
    @Override
    public Admin login(Admin admin) {
        return this.adminMapper.login(admin);
    }
}
