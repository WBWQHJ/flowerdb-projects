<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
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
            
            <h1 class="page-title">Users</h1>
                    <ul class="breadcrumb">
            <li><a href="index">Home Forward!</a> </li>
            <li class="active">Users</li>
        </ul>

        </div>
        <div class="main-content">
            
<div class="btn-toolbar list-toolbar">
    <button class="btn btn-primary"><i class="fa fa-plus"></i> <a href="New-User">New User</a></button>
<%--    <button class="btn btn-default">Import</button>--%>
<%--    <button class="btn btn-default">Export</button>--%>
  <div class="btn-group">
  </div>
</div>
<table class="table">
  <thead>
    <tr>
      <th>用户ID</th>
      <th>用户账号</th>
      <th>用户密码</th>
      <th>用户姓名</th>
      <th style="width: 3.5em;"></th>
    </tr>
  </thead>
  <tbody>

<%--  <c:forEach items="${olys}" var="o">--%>
<%--      <tr>--%>
<%--          <td>${o.id}</td>--%>
<%--          <td>${o.organizer}</td>--%>
<%--          <td>${o.address}</td>--%>
<%--          <td><fmt:formatDate value="${o.year}" pattern="yyyy-MM-dd"></fmt:formatDate></td>--%>
<%--          <td> <a href="${pageContext.request.contextPath}/deleteOly?id=${o.id}">删除 </a></td>--%>
<%--          <td><a href="${pageContext.request.contextPath}/selectOne?id=${o.id}">修改</a></td>--%>

<%--      </tr>--%>
<%--  </c:forEach>--%>
  <c:forEach items="${user}" var="user">
<tr>
    <td>${user.uID}</td>
    <td>${user.uNumber}</td>
    <td>${user.uPwd}</td>
    <td>${user.uName}</td>
    <td>
        <a href="User-modify?id=${user.uID}"><i class="fa fa-pencil"></i></a>
<%--        <a href="User-modify" role="button" data-toggle="modal"><i class="fa fa-trash-o"></i></a>--%>
<%--        <a href="userdelete?id=${user.uID}" class="delete-link" data-confirm="确定要删除该用户吗？"><i class="fa fa-trash-o"></i></a>--%>
    </td>
</tr>
  </c:forEach>
<%--    <tr>--%>
<%--      <td>1</td>--%>
<%--      <td>Mark</td>--%>
<%--      <td>Tompson</td>--%>
<%--      <td>the_mark7</td>--%>
<%--      <td>--%>
<%--          <a href="user.html"><i class="fa fa-pencil"></i></a>--%>
<%--          <a href="#myModal" role="button" data-toggle="modal"><i class="fa fa-trash-o"></i></a>--%>
<%--      </td>--%>
<%--    </tr>--%>
<%--    <tr>--%>
<%--      <td>2</td>--%>
<%--      <td>Ashley</td>--%>
<%--      <td>Jacobs</td>--%>
<%--      <td>ash11927</td>--%>
<%--      <td>--%>
<%--          <a href="user.html"><i class="fa fa-pencil"></i></a>--%>
<%--          <a href="#myModal" role="button" data-toggle="modal"><i class="fa fa-trash-o"></i></a>--%>
<%--      </td>--%>
<%--    </tr>--%>
<%--    <tr>--%>
<%--      <td>3</td>--%>
<%--      <td>Audrey</td>--%>
<%--      <td>Ann</td>--%>
<%--      <td>audann84</td>--%>
<%--      <td>--%>
<%--          <a href="user.html"><i class="fa fa-pencil"></i></a>--%>
<%--          <a href="#myModal" role="button" data-toggle="modal"><i class="fa fa-trash-o"></i></a>--%>
<%--      </td>--%>
<%--    </tr>--%>
<%--    <tr>--%>
<%--      <td>4</td>--%>
<%--      <td>John</td>--%>
<%--      <td>Robinson</td>--%>
<%--      <td>jr5527</td>--%>
<%--      <td>--%>
<%--          <a href="user.html"><i class="fa fa-pencil"></i></a>--%>
<%--          <a href="#myModal" role="button" data-toggle="modal"><i class="fa fa-trash-o"></i></a>--%>
<%--      </td>--%>
<%--    </tr>--%>
<%--    <tr>--%>
<%--      <td>5</td>--%>
<%--      <td>Aaron</td>--%>
<%--      <td>Butler</td>--%>
<%--      <td>aaron_butler</td>--%>
<%--      <td>--%>
<%--          <a href="user.html"><i class="fa fa-pencil"></i></a>--%>
<%--          <a href="#myModal" role="button" data-toggle="modal"><i class="fa fa-trash-o"></i></a>--%>
<%--      </td>--%>
<%--    </tr>--%>
<%--    <tr>--%>
<%--      <td>6</td>--%>
<%--      <td>Chris</td>--%>
<%--      <td>Albert</td>--%>
<%--      <td>cab79</td>--%>
<%--      <td>--%>
<%--          <a href="user.html"><i class="fa fa-pencil"></i></a>--%>
<%--          <a href="#myModal" role="button" data-toggle="modal"><i class="fa fa-trash-o"></i></a>--%>
<%--      </td>--%>
<%--    </tr>--%>

  </tbody>
</table>

<%--<ul class="pagination">--%>
<%--  <li><a href="#">&laquo;</a></li>--%>
<%--  <li><a href="#">1</a></li>--%>
<%--  <li><a href="#">2</a></li>--%>
<%--  <li><a href="#">3</a></li>--%>
<%--  <li><a href="#">4</a></li>--%>
<%--  <li><a href="#">5</a></li>--%>
<%--  <li><a href="#">&raquo;</a></li>--%>
<%--</ul>--%>

<div class="modal small fade" id="myModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
        <div class="modal-header">
            <button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
            <h3 id="myModalLabel">Delete Confirmation</h3>
        </div>
        <div class="modal-body">
            <p class="error-text"><i class="fa fa-warning modal-icon"></i>Are you sure you want to delete the user?<br>This cannot be undone.</p>
        </div>
        <div class="modal-footer">
            <button class="btn btn-default" data-dismiss="modal" aria-hidden="true">Cancel</button>
            <button class="btn btn-danger" data-dismiss="modal">Delete</button>
        </div>
      </div>
    </div>
</div>
   <footer>
                <hr>

                
<%--                <p class="pull-right">Collect from <a href="http://www.cssmoban.com/" title="网页模板" target="_blank">网页模板</a></p>--%>
       <p class="pull-right">网上花店在线商城管理员端 </p>
                <p>© 2026 <a href="/yijunwen_war_exploded/index" target="_blank">想看首页吗？</a></p>
            </footer>
        </div>
    </div>


	<script src="<%=context%>/resources/bootstrap/js/bootstrap.js"
		type="text/javascript"></script>
	<script type="text/javascript">
		$("[rel=tooltip]").tooltip();
		$(function() {
			$('.demo-cancel-click').click(function() {
				return false;
			});
		});
	</script>


</body>
</html>
