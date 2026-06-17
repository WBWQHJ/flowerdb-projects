package com.wbw.controller;

import com.wbw.pojo.Good;
import com.wbw.pojo.Goodtype;
import com.wbw.pojo.PageResult;
import com.wbw.pojo.User;
import com.wbw.service.GoodListService;
import com.wbw.service.GoodTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class GoodListController {
     @Autowired
    private GoodListService goodListService;
    @Autowired
    private GoodTypeService goodTypeService;


    @RequestMapping("list")
    public String SelectAllList(HttpServletRequest request){
        int id = Integer.parseInt(request.getParameter("id"));
        int pageNum=1;
        int pageSize=6;
        PageResult pageResult = this.goodListService.SelectAllList(pageNum,pageSize,id);

        System.out.println("pages:"+pageResult.getPages());
        //获取当前页的数据列表
//        System.out.println(pageResult.getRows());
        request.setAttribute("good_list",pageResult);
        return "list";
    }

    @RequestMapping("your_page")
    public String SelectPage(HttpServletRequest request){
        int id = Integer.parseInt(request.getParameter("tid"));
        System.out.println("pagenum"+request.getParameter("PageNum"));
        int pageNum= Integer.parseInt(request.getParameter("PageNum"));
        int pageSize=6;
        PageResult pageResult = this.goodListService.SelectAllList(pageNum,pageSize,id);
        System.out.println(pageResult.getPages());
        request.setAttribute("good_list",pageResult);

        return "lists";
    }

    //获取商品详情表
    @RequestMapping("detail")
        public String  GoodDetails(HttpServletRequest request){
        int id = Integer.parseInt(request.getParameter("id"));
        List<Good> good=this.goodListService.GoodDetails(id);
        request.setAttribute("good_list",good);
        System.out.println("detail:"+good);
        return "detail";
        }


//通过这个商品详情表做些什么
        @RequestMapping("forwardDetail")
            public String forwardDetail(HttpSession session,HttpServletRequest request){

//           User user = (User) session.getAttribute("user");
//           if(user!=null){
//
//           }
//            System.out.println("Session"+user.getuName());
            List<Good>goods= (List<Good>) request.getAttribute("good_list");
            System.out.println("goods"+goods);
              return "detail";
            }



    //通过gdName查找商品
    @RequestMapping("seach")
    public String SelectOne(HttpServletRequest request){
        String gdName = request.getParameter("keywords");
        List <Good> goods = this.goodListService.SelectOne(gdName);
        System.out.println(goods);
        request.setAttribute("goods",goods);
        return "seach";
    }


//
//     @RequestMapping("list")
//    public String Select(HttpServletRequest request){
//         int id = Integer.parseInt(request.getParameter("id"));
//         System.out.println(id);
//         List<Good> goods = this.goodListService.AllGood(id);
//         System.out.println(goods);
//         request.setAttribute("good_list",goods);
//         return "list";
//     }

}
