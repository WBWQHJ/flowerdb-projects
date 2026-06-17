<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
  String context = request.getContextPath();
  String upload = context + request.getServletContext().getInitParameter("upload");
%>
<!-- top部件 -->
<jsp:include page="common/top.jsp"></jsp:include>
<!-- /top部件 -->
<!-- start content -->
<div class="container">

  <div class="women-product">
    <div class=" w_content">
      <div class="women">
        <a href="#"><h4>查询结果</h4></a>
        <div class="clearfix"></div>
      </div>
    </div>
    <!-- grids_of_4 -->
    <div id="goodList" class="grid-product">
      <c:forEach items="${goods}" var="good">
        <div class="  product-grid">
          <div class="content_box">
            <a href="detail?id=${good.gdID}">
              <div class="left-grid-view grid-view-left">
                <img src="<%=upload%>/${good.gdImage}"
                     class="img-responsive watch-right" alt="" />
                <div class="mask">
                  <div class="info">Quick View</div>
                </div>
              </div>
            </a>
          </div>
          <h4>
            <a href="#">${good.gdName}</a>
          </h4>
          <p>销售数量：${good.gdQuantity}</p>
          价格：¥ ${good.gdPrice}
        </div>
      </c:forEach>
      <div class="clearfix"></div>
    </div>
  </div>
  <!-- left.jsp -->
  <jsp:include page="common/left.jsp"></jsp:include>
  <!-- /left.jsp -->
  <div class="clearfix"></div>
</div>
<!---->
<jsp:include page="common/bottom.jsp"></jsp:include>
<!-- 引入jQuery，AJAX依赖 -->
<script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
<script>
  // 页面加载完才执行
  $(function(){

    // 给搜索按钮加点击事件
    $("#searchBtn").click(function(e){
      // 阻止表单默认刷新页面
      e.preventDefault();

      // 获取搜索框输入的内容
      let keywords = $("input[name='keywords']").val();

      // 发送 AJAX 请求（核心！）
      $.ajax({
        // 你后端的搜索地址
        url: "seach",
        // 请求方式
        type: "post",
        // 传给后端的搜索关键词
        data: { keywords: keywords },

        // 请求成功 → 局部刷新商品列表
        success: function(res){
          // 把新的搜索结果渲染到页面
          $("body").html(res);
        }
      });
    });
  })
</script>
</body>
</html>