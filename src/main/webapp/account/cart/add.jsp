<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
    String context = request.getContextPath();
    String upload = context + request.getServletContext().getInitParameter("upload");
%>
<%
    Object user = session.getAttribute("user");
    if (user == null) {
%>
<script>
    alert("请先登录!");
    window.location.href = "<%= request.getContextPath() %>/sign-in";
</script>
<%
    }
%>
<!-- top部件 -->
<jsp:include page="../../common/top.jsp"></jsp:include>
<!-- /top部件 -->
<div class="container">
    <div class="col-sm-1"></div>
    <div class="col-sm-10">
        <div class="cart">
            <form class="form-horizontal" method="post" action="<%=context %>/account/cart/toAddress">
                <div class="col-sm-12">
                    <h3>
                        <i class="fa fa-shopping-cart"></i> 购物车
                    </h3>
                    <table class="table">
                        <thead>
                        <tr>
                            <th><input type="checkbox" id="selectAll"> 全选</th>
                            <th>商品</th>
                            <th>价格</th>
                            <th>数量</th>
                            <th>小计</th>
                            <th></th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${list}" var="scar">
                            <tr>
                                <td><input type="checkbox" name="scid" value="${scar.scID}" class="itemCheckbox"></td>
                                <td>
                                    <img style="width: 50px; height: 50px"
                                         class="img-thumbnail" id="gdImage"
                                         src="<%=context %>/upload/${scar.gdImage}" /> ${scar.gdName}
                                    <input type="hidden" name="gdID" value="${scar.gdID}" />
                                </td>
                                <td>¥ <span class="Price">${scar.gdPrice }</span></td>
                                <td>
                                    <div class="form-group">
                                        <input type="text" class="form-control scNumInput" style="width: 50px"
                                               name="scNum" value="${scar.scNum }" autocomplete="off"
                                               data-scid="${scar.scID}" />
                                    </div>
                                </td>
                                <td>¥ <span class="subtotal">${scar.scNum * scar.gdPrice }</span></td>
                                <td><a href="delete?id=${scar.scID}"><i
                                        class="fa fa-trash-o fa-lg" aria-hidden="true"></i></a></td>
                            </tr>
                        </c:forEach>
                        <tr><th colspan="6"></th></tr>
                        </tbody>
                    </table>
                    <div>
                        <div class="col-sm-10"><h4>总价</h4></div>
                        <div class="col-sm-2"><h4>¥ <span class="total"></span></h4>
                            <input type="hidden" name="oTotal" value="" /></div>
                    </div>
                    <div>
                        <label class="col-sm-10 control-label"></label>
                        <div class="col-sm-2 account-but">
                            <input type="submit" value="结算" />
                        </div>
                    </div>
                </div>
            </form>
        </div>
    </div>
</div>
<!---->
<jsp:include page="../../common/bottom.jsp"></jsp:include>
<!---->
<jsp:include page="../../common/msg.jsp"></jsp:include>
</body>

<script type="text/javascript">
    $(function() {
        computeTotal();

        // ========== 自动保存数量（修改后立即更新数据库）==========
        $('.scNumInput').each(function() {
            var $input = $(this);
            var originalValue = $input.val();

            $input.on('change', function() {
                var newValue = $(this).val();
                if (!/^\d+$/.test(newValue) || parseInt(newValue) <= 0) {
                    alert('数量必须是正整数');
                    $(this).val(originalValue);
                    computeTotal();
                    return;
                }

                if (newValue === originalValue) {
                    return;
                }

                var scID = $(this).data('scid');
                if (!scID) {
                    console.error('未找到 scID');
                    return;
                }

                $.ajax({
                    url: '<%=context %>/account/cart/updateNum',
                    type: 'POST',
                    data: {
                        scID: scID,
                        scNum: newValue
                    },
                    dataType: 'json',
                    success: function(res) {
                        if (res.status === 'success') {
                            originalValue = newValue;
                            computeTotal();
                        } else {
                            alert('更新失败：' + (res.message || '未知错误'));
                            $input.val(originalValue);
                            computeTotal();
                        }
                    },
                    error: function() {
                        alert('网络错误，请重试');
                        $input.val(originalValue);
                        computeTotal();
                    }
                });
            });
        });

        // ========== 单个复选框点击事件 ==========
        $('.itemCheckbox').on('change', function() {
            computeTotal();
        });

        // ========== 全选/取消全选 ==========
        $('#selectAll').click(function() {
            $('.itemCheckbox').prop('checked', $(this).prop('checked'));
            computeTotal();
        });

        // ========== BootstrapValidator 配置 ==========
        $('form').bootstrapValidator({
            feedbackIcons : {
                valid : ' ',
                invalid : ' ',
                validating : 'glyphicon glyphicon-refresh'
            },
            container : 'tooltip',
            fields : {
                'scNum' : {
                    validators : {
                        notEmpty : {
                            message : '不能为空'
                        },
                        digits : {
                            message : '只能输入数字'
                        }
                    }
                }
            }
        }).on('success.form.bv', function(e) {
            // 检查是否勾选商品
            if ($('.itemCheckbox:checked').length === 0) {
                e.preventDefault();
                alert('请至少选择一件商品进行结算');
                return false;
            }

            // 先清除所有商品行的禁用状态（避免残留）
            $('tbody tr').each(function() {
                $(this).find('input, select, textarea').prop('disabled', false);
            });

            // 对未勾选商品行的所有表单元素禁用（使其不提交）
            $('tbody tr').each(function() {
                var $row = $(this);
                var $checkbox = $row.find('.itemCheckbox');
                if (!$checkbox.is(':checked')) {
                    $row.find('input, select, textarea').prop('disabled', true);
                }
            });

            return true;
        }).on('success.field.bv', function(e, data) {
            computeTotal();
        });
    });

    // 计算总价和小计（只累加勾选商品）
    function computeTotal() {
        var total = 0.00;
        $('tbody tr').each(function(index) {
            var $row = $(this);
            var price = parseFloat($row.find('.Price').text());
            var num = parseInt($row.find('.scNumInput').val());
            if (isNaN(num)) num = 0;
            var subtotal = price * num;
            // 更新该行小计显示
            $row.find('.subtotal').text(subtotal.toFixed(2));
            // 仅当该行复选框被选中时，累加到总价
            if ($row.find('.itemCheckbox').is(':checked')) {
                total += subtotal;
            }
        });
        $(".total").text(total.toFixed(2));
        $("input[name='oTotal']").val(total.toFixed(2));
    }
</script>
</html>