<%@ page language="java" contentType="text/html; charset=UTF-8" isELIgnored="false" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%
  String context = request.getContextPath();
%>
<!-- 头部开始 -->
<jsp:include page="common/top.jsp"></jsp:include>
<!-- 头部结束 -->

<!-- 左边菜单开始 -->
<jsp:include page="common/left.jsp"></jsp:include>
<!-- 左边菜单结束 -->

<div class="content">
  <div class="header">
    <h1 class="page-title">会员列表</h1>
    <ul class="breadcrumb">
      <li><a href="#">首页</a></li>
      <li><a href="#">会员管理</a></li>
      <li class="active">会员列表</li>
    </ul>
  </div>

  <div class="main-content">
    <div class="btn-toolbar list-toolbar">
      <div class="btn-group">
        <form action="search" method="post" class="form-inline">
          <div class="form-group">
            <input class="form-control" style="width: 300px" placeholder="输入用户名或者手机"
                   type="text" name="keywords" />
            <button class="btn btn-default" type="submit">
              <i class="fa fa-search"></i> 查询
            </button>
          </div>
        </form>
      </div>
    </div>
    <div id="delete-success-popup" style="display:none;">
      用户删除成功！
    </div>
    <table class="table">
      <thead>
      <tr>
        <th>#</th>
        <th>用户名</th>
        <th>性别</th>
        <th>手机</th>
        <th>Email</th>
        <th>注册日期</th>
        <th style="width: 3.5em;"></th>
      </tr>
      </thead>
      <tbody>

      <c:forEach items="${list}" var="user"  varStatus="status">
        <tr>
          <td>${status.count}</td>
          <td>${user.uName }</td>
          <td>${user.uSex }</td>
          <td>${user.uPhone }</td>
          <td>${user.uEmail }</td>
          <td> <fmt:formatDate value="${user.uRegTime}" pattern="yyyy-MM-dd HH:mm:ss"></fmt:formatDate></td>
          <td><a href="user-edit?id=${user.uID }"><i
                  class="fa fa-pencil"></i></a>
<%--            <a href="userdelete?id=${user.uID }" role="button" data-toggle="modal"><i class="fa fa-trash-o"></i></a>--%>
            <a href="userdelete?id=${user.uID}" class="delete-link" data-confirm="确定要删除该用户吗？"><i class="fa fa-trash-o"></i></a>
              <i class="fa fa-trash-o"></i>
            </a>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
    <jsp:include page="common/alert.jsp"></jsp:include>
    <!-- 底部开始 -->
    <%@ include file="common/bottom.jsp"%>
    <!-- 底部结束 -->
  </div>
</div>

