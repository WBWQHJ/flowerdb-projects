package com.wbw.controller;

import com.wbw.pojo.Good;
import com.wbw.pojo.Goodtype;
import com.wbw.service.AdminService;
import com.wbw.service.GoodListService;
import com.wbw.service.GoodTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
public class AdminGoodController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private GoodListService goodListService;
    @Autowired
    private GoodTypeService goodTypeService;

    @RequestMapping("/admin/good/add")
    public String GoodAdd(HttpServletRequest request) {

        List<Goodtype> list = this.goodTypeService.SelectGoodType();
        request.setAttribute("goodtypes", list);

        return "/admin/good-add";
    }




    @RequestMapping("/admin/good/add1")
    public String handleFileUpload(MultipartFile fileImage, HttpServletRequest request,Good good) {
        System.out.println(1);
        String originalFileName = null;
        if (!fileImage.isEmpty()) {
            String saveDirectory = "G:\\IDEAWORK。\\yijunwen\\src\\main\\webapp\\upload"; // 保存文件的文件夹
            File directory = new File(saveDirectory);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            originalFileName = fileImage.getOriginalFilename();
            System.out.println(originalFileName);
            good.setGdImage(originalFileName);
            String filePath = saveDirectory + File.separator + originalFileName;
            try {
                fileImage.transferTo(new File(filePath));
                // 输出文件名到控制台
                System.out.println("文件名：" + originalFileName);
                // 保存文件成功，进行其他业务逻辑
                // ...
            } catch (IOException e) {
                System.out.println("文件保存失败：" + e.getMessage());
                // 文件保存失败
                // ... System.out.println("文件保存失败：" + e.getMessage());
            }
        } else {
            System.out.println(2);
            // 文件为空
            // ...
        }
        System.out.println("gdName"+good.getGdName());

        String gdCode =this.goodListService.MAXGOODCode();
        System.out.println("gdCode" + gdCode);


        int i = Integer.parseInt(gdCode)+1;
        gdCode= String.valueOf(i);
        System.out.println("gdCode" + gdCode);
        good.setGdCode(gdCode);
        this.goodListService.InsertGood(good);

        return "redirect:/admin/good/good";
    }





    @RequestMapping("/admin/good/good")
    public String goodlist(HttpServletRequest request){
        System.out.println("2002");
        List<Goodtype> list = this.goodTypeService.SelectGoodType();
        request.setAttribute("goodtype",list);

        List<Good> goodlist = this.goodListService.SelectGood();
        request.setAttribute("goodlist",goodlist);


        return "/admin/good";
    }



    @RequestMapping("/admin/good/Gooddelete")
    public String goodDelete(HttpServletRequest request){
        int gdID = Integer.parseInt(request.getParameter("gdID"));
        System.out.println("gdID"+gdID);
        this.goodListService.DeleteGood(gdID);
        List<Goodtype> list = this.goodTypeService.SelectGoodType();
        request.setAttribute("goodtype",list);

        List<Good> goodlist = this.goodListService.SelectGood();
        request.setAttribute("goodlist",goodlist);
        return "redirect:/admin/good/good";
    }


//    @RequestMapping("/admin/good/search")
//    public String searchGood(HttpServletRequest request){
//        String gdName = request.getParameter("gdName");
//        List <Good> goods = this.goodListService.SelectOne(gdName);
//        System.out.println(goods);
//        List<Goodtype> list = this.goodTypeService.SelectGoodType();
//        request.setAttribute("goodtype",list);
//
//        request.setAttribute("goodlist",goods);
//        return "/admin/goodsearch";
//
//    }





    @RequestMapping("/admin/good/edit")
    public String goodedit(HttpServletRequest request){
      int gdID = Integer.parseInt(request.getParameter("gdID"));
      Good good = this.goodListService.GoodDetail(gdID);
        System.out.println("good"+good);
      request.setAttribute("good",good);
        List<Goodtype> list = this.goodTypeService.SelectGoodType();
        request.setAttribute("list",list);
        return "/admin/good-edit";
    }

    @RequestMapping("/admin/good/goodedit")
    public String edit(Good good, HttpServletRequest request, MultipartFile fileImage) {

        // 1. 先查旧数据（保留原图）
        Good oldGood = goodListService.GoodDetail(good.getGdID());

        // 2. 有新图片 → 处理
        if (fileImage != null && !fileImage.isEmpty()) {
            String saveDirectory = "G:\\IDEAWORK。\\yijunwen\\src\\main\\webapp\\upload";
            File dir = new File(saveDirectory);
            if (!dir.exists()) dir.mkdirs();

            String fileName = fileImage.getOriginalFilename();
            // 建议加UUID避免重名覆盖：
            // String fileName = UUID.randomUUID() + "_" + fileImage.getOriginalFilename();

            try {
                fileImage.transferTo(new File(saveDirectory, fileName));
                good.setGdImage(fileName); // 新图片
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // 3. 没传新图 → 用旧图
            good.setGdImage(oldGood.getGdImage());
        }

        // 4. 更新
        goodListService.updateGood(good);
        return "redirect:/admin/good/good";
    }



    // 搜索/筛选请求（处理表单提交）
    @RequestMapping("/admin/good/search_tid")
    public String search(
            @RequestParam(value = "tid", defaultValue = "0") Integer tid,
            @RequestParam(value = "gdName", required = false) String gdName,
            Model model) {

        // 1. 处理参数（防止null）
        if (gdName == null) {
            gdName = "";
        }

        // 2. 调用Service查询商品
        List<Good> goodlist = goodListService.searchGoods(tid, gdName);

        // 3. 同时查询所有类别，保证下拉框数据不变
        List<Goodtype> goodtype = this.goodTypeService.SelectGoodType();

        // 4. 把数据存入Model，返回页面
        model.addAttribute("goodlist", goodlist);
        model.addAttribute("goodtype", goodtype);
        // 把当前选择的类别ID也传回去，让下拉框记住用户的选择
        model.addAttribute("selectedTid", tid);

        return "/admin/good";
    }
}
