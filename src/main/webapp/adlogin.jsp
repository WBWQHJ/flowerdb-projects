<%@ page language="java" contentType="text/html; charset=UTF-8"
		 pageEncoding="UTF-8" isELIgnored="false" %>
<%
	String context = request.getContextPath();
%>
<!doctype html>
<html lang="en">
<head>
	<meta charset="utf-8">
	<title>商城后台</title>
	<meta content="IE=edge,chrome=1" http-equiv="X-UA-Compatible">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<meta name="description" content="">
	<meta name="author" content="">

	<link rel="stylesheet" type="text/css" href="<%=context%>/resources/bootstrap/css/bootstrap.css">
	<link rel="stylesheet" href="<%=context%>/resources/bootstrap/css/font-awesome.css">
	<script src="<%=context%>/resources/bootstrap/js/jquery-3.4.1.min.js" type="text/javascript"></script>
	<link rel="stylesheet" type="text/css" href="<%=context%>/resources/bootstrap/css/theme.css">
	<link rel="stylesheet" type="text/css" href="<%=context%>/resources/bootstrap/css/premium.css">

	<style type="text/css">
		body {
			background-image: url("<%=context%>/upload/yunnian1.jpg");
			background-repeat: no-repeat;
			background-size: cover;
		}

		/*#line-chart {*/
		/*	height: 300px;*/
		/*	width: 800px;*/
		/*	margin: 0px auto;*/
		/*	margin-top: 1em;*/
		/*}*/

		.navbar-default .navbar-brand, .navbar-default .navbar-brand:hover {
			color: #fff;
		}

		<%--.dialog .panel.panel-default {--%>
		<%--	background-color: transparent;--%>
		<%--	/*border-color: transparent;*/--%>
		<%--}--%>

		<%--/*.panel.panel-default {*/--%>
		<%--/*	!*border-color: #00BFF0;*!*/--%>
		<%--/*	background-color: transparent;*/--%>
		<%--/*}*/--%>

		<%--.panel-heading.no-collapse {--%>
		<%--	background-color: transparent;--%>
		<%--}--%>

		<%--input.form-control {--%>
		<%--	/*background-color: #eba606;*/--%>
		<%--	/*color: #fff;*/--%>
		<%--	background-color: transparent;--%>
		<%--	color: #00BFF0;--%>
		/*}*/


		.yun {
			width: 300px;
			margin: 0 auto;
			padding: 20px;
			background-color: transparent;
			border: 1px solid rgba(255, 245, 245, 0.35);
		}

		.yun-head {
			font-size: 18px;
			text-align: center;
			margin-bottom: 20px;
			color: white;
			border: 1px solid rgba(255, 245, 245, 0.2);
		}

		.yun-body {
			position: relative;
		}

		.form-group {
			margin-bottom: 20px;
		}

		label {
			display: block;
			margin-bottom: 5px;
			font-weight: bold;
			color: white;
		}

		input[type="text"],
		input[type="password"] {
			width: 100%;
			padding: 8px;
			background-color: transparent;

			/*border: none;*/
			border: 1px solid rgba(255, 245, 245, 0.2);
			border-radius: 0;
			color: white;
		}

		button[type="submit"] {
			display: block;
			width: 100%;
			padding: 8px;
			color: #fff;
			/*border: none;*/
			border: 1px solid rgba(255, 245, 245, 0.9);
			border-radius: 3px;
			cursor: pointer;
		}
		.yunSubmit {
			background-color: rgba(255, 255, 255, 0.3);
			color: rgba(	255, 245, 245, 0.9);
		}
		.remember-me {
			display: block;
			margin-top: 10px;
			text-align: right;
			color:rgba(	255, 252, 252, 0.9);
		}
		/*.navbar-brand {*/
		/*	color: white;*/
		/*}*/
		.span12::placeholder {
			color: rgba(	255, 255, 225, 0.9);
		}
		/* .login-container {*/
		/*	 width: 300px;*/
		/*	 margin: 0 auto;*/
		/*	 padding: 20px;*/
		/*	 background-color: transparent;*/
		/*	 border: 1px solid rgba(255, 255, 255, 0.3);*/
		/* }*/

		/*.login-header {*/
		/*	font-size: 18px;*/
		/*	text-align: center;*/
		/*	margin-bottom: 20px;*/
		/*	color: white;*/
		/*	border: 1px solid rgba(255, 255, 255, 0.3);*/
		/*}*/

		/*.login-body {*/
		/*	position: relative;*/
		/*}*/

		/*.form-group {*/
		/*	margin-bottom: 20px;*/
		/*}*/

		/*label {*/
		/*	display: block;*/
		/*	margin-bottom: 5px;*/
		/*	font-weight: bold;*/
		/*	color: white;*/
		/*}*/

		/*input[type="text"],*/
		/*input[type="password"] {*/
		/*	width: 100%;*/
		/*	padding: 8px;*/
		/*	background-color: transparent;*/
		/*	border: 1px solid rgba(255, 255, 255, 0.3);*/
		/*	border-radius: 0;*/
		/*	color: white;*/
		/*}*/

		/*button[type="submit"] {*/
		/*	display: block;*/
		/*	width: 100%;*/
		/*	padding: 8px;*/
		/*	color: #fff;*/
		/*	border: 1px solid rgba(255, 255, 255, 0.3);*/
		/*	border-radius: 3px;*/
		/*	cursor: pointer;*/
		/*	background-color: rgba(255, 255, 255, 0.5);*/
		/*}*/

		/*.remember-me {*/
		/*	display: block;*/
		/*	margin-top: 10px;*/
		/*	text-align: right;*/
		/*	color: burlywood;*/
		/*}*/
	</style>

</head>
<body class=" theme-blue theme-3">

<script type="text/javascript">
	$(function() {
		var uls = $('.sidebar-nav > ul > *').clone();
		uls.addClass('visible-xs');
		$('#main-menu').append(uls.clone());
	});
</script>


<div class="navbar navbar-default" role="navigation">
	<div class="navbar-header">
			<span class="navbar-brand"><span
					class="glyphicon glyphicon-shopping-cart"></span> 网上花店在线商城</span>
	</div>

	<div class="navbar-collapse collapse" style="height: 1px;"></div>
</div>
</div>

<div class="dialog">
<%--	<div class="panel" style="background-color: transparent;" >--%>
<%--		<p class="panel-body" style="background-color: transparent;">管理员登录</p>--%>
<%--		<div class="panel-body " style="top: 100px;">--%>
<%--			<form id="form1" action="<%=context%>/adlogins" method="post">--%>
<%--				<div class="form-group" style="margin-top: 20px;">--%>
<%--					<label>用户名</label> <input name="aName" type="text" placeholder="请输入用户名" class="form-control span12">--%>
<%--				</div>--%>
<%--				<div class="form-group" style="margin-top: 20px;">--%>
<%--					<label>密码</label> <input type="password" name="aPwd" placeholder="请输入密码"--%>
<%--											   class="form-control span12 form-control">--%>
<%--				</div>--%>
<%--				<button type="submit" class="btn btn-primary pull-right">登录</button>--%>
<%--				<label class="remember-me"><font color="red">${msg}</font></label>--%>
<%--				<div class="clearfix"></div>--%>
<%--			</form>--%>
<%--		</div>--%>
<%--	</div>--%>

	<div class="yun" >
		<p class="yun-head">管理员登录</p>
		<div class="yun-body " style="top: 100px;">
			<form id="form1" action="<%=context%>/adlogins" method="post">
				<div class="form-group" style="margin-top: 20px;">
					<label>用户名</label> <input name="aName" type="text" placeholder="请输入用户名" class="form-control span12">
				</div>
				<div class="form-group" style="margin-top: 20px;">
					<label>密码</label> <input type="password" name="aPwd" placeholder="请输入密码"
											   class="form-control span12 ">
				</div>
				<button type="submit" class="yunSubmit">登录</button>
				<label class="remember-me"><font>${msg}</font></label>
				<div class="clearfix"></div>
			</form>
		</div>
	</div>

<%--	<div class="login-container">--%>
<%--		<div class="login-header">管理员登录</div>--%>
<%--		<div class="login-body">--%>
<%--			<form id="form1" action="<%=context%>/adlogins" method="post">--%>
<%--				<div class="form-group">--%>
<%--					<label>用户名</label>--%>
<%--					<input name="aName" type="text" placeholder="请输入用户名" class="form-control span12">--%>
<%--				</div>--%>
<%--				<div class="form-group">--%>
<%--					<label>密码</label>--%>
<%--					<input type="password" name="aPwd" placeholder="请输入密码" class="form-control span12 form-control">--%>
<%--				</div>--%>
<%--				<button type="submit">登录</button>--%>
<%--				<label class="remember-me"><font color="red">${msg}</font></label>--%>
<%--				<div class="clearfix"></div>--%>
<%--			</form>--%>
<%--		</div>--%>
<%--</div>--%>

</div>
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
