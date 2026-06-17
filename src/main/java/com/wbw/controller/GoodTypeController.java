package com.wbw.controller;

import com.wbw.pojo.Good;
import com.wbw.pojo.Goodtype;
import com.wbw.service.GoodListService;
import com.wbw.service.GoodTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class GoodTypeController {
    @Autowired
   private GoodTypeService goodTypeService;
    @Autowired
    private GoodListService goodListService;
//主页运行会加载的页面
    @RequestMapping("index")
    public String geindex(HttpServletRequest request){
        List<Goodtype> goodTypes= this.goodTypeService.SelectGoodType();
        request.getSession().setAttribute("goodtype",goodTypes);
        System.out.println(goodTypes);

        List<Good> goods = this.goodListService.NewGood();
        request.getSession().setAttribute("good_list",goods);
        return  "index";
    }
}
