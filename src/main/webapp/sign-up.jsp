<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
	String context = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
	<title>注册</title>
	<link href="<%=context%>/resources/bootstrap/css/bootstrap.css"
		  rel="stylesheet" type="text/css" media="all" />
	<link rel="stylesheet"
		  href="<%=context%>/resources/bootstrap/css/bootstrapValidator.min.css" />

	<link rel="stylesheet"
		  href="<%=context%>/resources/bootstrap/css/font-awesome.css">
	<!--theme-style-->
	<link href="<%=context%>/resources/styles/style.css" rel="stylesheet"
		  type="text/css" media="all" />
	<!--//theme-style-->
	<meta name="viewport"
		  content="width=device-width, initial-scale=1, maximum-scale=1">
	<!--fonts-->
	<link href='<%=context%>/resources/bootstrap/css/font-gooleapis.css'
		  rel='stylesheet' type='text/css'>

	<link rel="stylesheet" type="text/css"
		  href="<%=context%>/resources/styles/style.css" />
	<!--//fonts-->
	<script src="<%=context%>/resources/bootstrap/js/jquery.min.js"></script>
	<script src="<%=context%>/resources/js/jquery.easydropdown.js"></script>
	<!--script-->
	<script src="<%=context%>/resources/bootstrap/js/bootstrap.js"
			type="text/javascript"></script>
	<script
			src="<%=context%>/resources/bootstrap/js/bootstrapValidator.min.js"
			type="text/javascript"></script>

</head>
<body>
<div class="header">
	<div class="top-header">
		<div class="container">
			<div class="top-header-left">
				<img style="height: 20px"
					 src="<%=context%>/resources/images/logowhite.png" />
			</div>
			<div class="top-header-right">
				<a href="sign-in" class="label"><i class="fa fa-key">
				</i> 登录</a>
				<div class="clearfix"></div>
			</div>
			<div class="clearfix"></div>
		</div>
	</div>
</div>
<!-- /head部件 -->

<div class="register">
	<form class="form-horizontal" method="post" action="signup">
		<div class="  register-top-grid">
			<div class="form-group">
				<div class="col-sm-2"></div>
				<div class="col-sm-10">
					<h3>
						<i class="fa fa-address-card-o fa-lg fa-fw"></i> 会员注册
					</h3>
				</div>
			</div>

			<div class="mation">
				<div class="row">
					<label class="col-sm-2"></label>
					<div class="col-sm-5 <c:if test='${msg==null }'>hide</c:if>">
						<p>${msg}</p>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><span>用户姓名*</span></label>
					<div class="col-sm-5">
						<input type="text" name="uName" />
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><span>用户账号*</span></label>
					<div class="col-sm-5">
						<input type="text" name="uNumber" />
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><span>密码*</span></label>
					<div class="col-sm-5">
						<input type="password" name="uPwd" />
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><span>确认密码*</span></label>
					<div class="col-sm-5">
						<input type="password" name="urepwd" />
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><span>性别*</span></label>
					<div class="col-sm-5">
						<label class="checkbox-inline" style="border: 0"> <input
								type="radio" name="uSex" checked="checked" value="男" />男<i
								style="margin-left: 5px"></i>
							<input type="radio" name="uSex" value="女"/>
							女
						</label>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><span>出生日期*</span></label>
					<div class="col-sm-5">
						<input name="uBirth" type="date"
							   style="width: 60%; height: 36px;" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label"><span>手机*</span></label>
					<div class="col-sm-5">
						<input type="text" name="uPhone" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label"><span>Email*</span></label>
					<div class="col-sm-5">
						<input type="email" name="uEmail" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label"><span>QQ*</span></label>
					<div class="col-sm-5">
						<input type="text" name="uQQ" />
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"></label>
					<div class="col-sm-10 register-but">

						<input type="submit" value="注册" />
					</div>
				</div>
			</div>
		</div>
	</form>
</div>


<script>
	// 注册成功后弹窗提示（保留原有逻辑）
	if ('${successMsg}' !== '') {
		alert("${successMsg}");
		setTimeout(function() {
			window.location.href = "/yijunwen_war_exploded/sign-in";
		}, 0);
	}

	$(function() {
		$('form').bootstrapValidator({
			message: 'This value is not valid',
			feedbackIcons: {
				valid: 'glyphicon glyphicon-ok',
				invalid: 'glyphicon glyphicon-remove',
				validating: 'glyphicon glyphicon-refresh'
			},
			fields: {
				uName: {
					validators: {
						notEmpty: {
							message: '用户姓名不能为空'
						},
						regexp: {
							regexp: /^[\u4e00-\u9fa5a-zA-Z·]{2,20}$/,
							message: '姓名只能包含中文、字母或间隔号，长度2-20位'
						}
					}
				},
				uNumber: {
					validators: {
						notEmpty: {
							message: '用户账号不能为空'
						},
						stringLength: {
							min: 8,
							message: '用户账号长度不能少于8位'
						},
						regexp: {
							regexp: /^[a-zA-Z0-9_]{8,}$/,
							message: '账号只能由字母、数字、下划线组成'
						}
					}
				},
				uPwd: {
					validators: {
						notEmpty: {
							message: '密码不能为空'
						},
						stringLength: {
							min: 8,
							message: '密码长度不能少于8位'
						}
					}
				},
				urepwd: {
					validators: {
						notEmpty: {
							message: '确认密码不能为空'
						},
						identical: {
							field: 'uPwd',
							message: '密码和确认密码不一致'
						}
					}
				},
				uBirth: {
					validators: {
						notEmpty: {
							message: '生日不能为空'
						}
						// 日期由 type="date" 控件保证格式，无需额外正则
					}
				},
				uPhone: {
					validators: {
						notEmpty: {
							message: '手机不能为空'
						},
						regexp: {
							regexp: /^1[3-9]\d{9}$/,
							message: '请输入正确的11位手机号码'
						}
					}
				},
				uEmail: {
					validators: {
						notEmpty: {
							message: '邮箱不能为空'
						},
						emailAddress: {
							message: '不是有效的邮箱格式'
						}
					}
				},
				uQQ: {
					validators: {
						notEmpty: {
							message: 'QQ不能为空'
						},
						regexp: {
							regexp: /^\d{5,11}$/,
							message: 'QQ号为5-11位数字'
						}
					}
				}
			}
		});
	});
</script>
</body>
</html>

