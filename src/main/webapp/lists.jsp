<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
    <div class="grid-product">
      <c:forEach items="${good_list.rows}" var="good">
        <div class="  product-grid">
          <div class="content_box">
            <a href="detail?id=${good.gdID}">
              <div class="left-grid-view grid-view-left">
                <img src="<%=upload%>/${good.gdImage}" class="img-responsive watch-right" alt="" />
                <div class="mask">
                  <div class="info">点击浏览</div>
                </div>
              </div>
            </a>
          </div>
          <h4>
            <a href="detail?id=${good.gdID}">${good.gdName}</a>
          </h4>
          <p>销售数量：${good.gdSaleQty}</p>
          价格：¥ ${good.gdPrice}
        </div>
      </c:forEach>

      <div class="clearfix">


      </div>

    </div>
  </div>
  <!-- Pagination -->
<%--  <div class="pagination">--%>
<%--    <c:if test="${good_list.pages > 1}">--%>
<%--      <ul>--%>
<%--        <li><a href="your_page?tid=${good_list.tid}&PageNum=${good_list.pageNum - 1}">&laquo; 上一页</a></li>--%>
<%--        <c:forEach begin="1" end="${good_list.pages}" var="page">--%>
<%--          <li><a href="your_page?tid=${good_list.tid}&PageNum=${page}">${page}</a></li>--%>
<%--        </c:forEach>--%>
<%--        <li><a href="your_page?tid=${good_list.tid}&PageNum=${good_list.pageNum + 1}">下一页 &raquo;</a></li>--%>
<%--      </ul>--%>
<%--    </c:if>--%>
<%--  </div>--%>
  <!-- /Pagination -->

</div>
<!-- left.jsp -->
<jsp:include page="common/left.jsp"></jsp:include>
<!-- /left.jsp -->
<div class="clearfix">
  <div class="page">
    <c:if test="${good_list.pages > 1}">
      <ul>
        <c:if test="${good_list.pageNum > 1}">
          <li><a href="your_page?tid=${good_list.tid}&PageNum=${good_list.pageNum - 1}"><p>上一页</p></a></li>
        </c:if>

        <c:forEach begin="1" end="${good_list.pages}" var="page">
          <li>
            <a href="your_page?tid=${good_list.tid}&PageNum=${page}"
               class="${page == good_list.pageNum ? 'active' : ''}">
                ${page}
            </a>
          </li>
        </c:forEach>

        <c:if test="${good_list.pageNum < good_list.pages}">
          <li><a href="your_page?tid=${good_list.tid}&PageNum=${good_list.pageNum + 1}"><p>下一页</p></a></li>
        </c:if>
      </ul>
    </c:if>
  </div>
</div>
</div>
<!---->
<jsp:include page="common/bottom.jsp"></jsp:include>

</body>
</html>