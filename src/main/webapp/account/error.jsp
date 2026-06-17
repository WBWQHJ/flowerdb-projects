<%--
  Created by IntelliJ IDEA.
  User: Dennis
  Date: 2022/10/26
  Time: 10:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  String context = request.getContextPath();
  String upload = context + request.getServletContext().getInitParameter("upload");
%>
<html>
<head>
  <script type="text/javascript" language="javascript">
    alert("库存不足，请检查");                                            // 弹出错误信息
    window.location='<%=context%>/index' ;                            // 跳转到主页
  </script>

</head>
<body>

</body>
</html>
