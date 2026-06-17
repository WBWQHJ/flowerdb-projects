<%@ page language="java" contentType="text/html; charset=UTF-8"
		 pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="sub-cate">
	<div class=" top-nav rsidebar span_1_of_left">
		<h3 class="cate">商品分类</h3>
		<ul class="menu">
			<ul class="kid-menu ">
				<c:forEach items="${sessionScope.goodtype}" var="i">
					<li><a href="list?id=${i.tID }">
<%--						<i class="fa fa-angle-double-right"></i>--%>
	      ❀	  ${i.tName }	❀ </a></li>
				</c:forEach>
			</ul>

		</ul>
		<h3 class="cate" style="cursor:pointer;padding:8px 10px;border-radius:4px;transition:all 0.2s;"
			onmouseover="this.style.background='#eee';this.style.color='#0066cc'"
			onmouseout="this.style.background='';this.style.color=''"
			onmousedown="this.style.background='#ddd'"
			onmouseup="window.location.href='/yijunwen_war_exploded/index'">
			首页
		</h3>
	</div>
	<!--initiate accordion-->
	<script type="text/javascript">
		$(function() {
			var menu_ul = $('.menu > li > ul'), menu_a = $('.menu > li > a');
			menu_ul.hide();
			menu_a.click(function(e) {
				e.preventDefault();
				if (!$(this).hasClass('active')) {
					menu_a.removeClass('active');
					menu_ul.filter(':visible').slideUp('normal');
					$(this).addClass('active').next().stop(true, true)
							.slideDown('normal');
				} else {
					$(this).removeClass('active');
					$(this).next().stop(true, true).slideUp('normal');
				}
			});

		});
	</script>
</div>
