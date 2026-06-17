<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<<%
    String context = request.getContextPath();
    String upload = context + request.getServletContext().getInitParameter("upload");
%>

<<jsp:include page="../../common/top.jsp"></jsp:include>

<link rel="stylesheet" href="<%=context%>/resources/bootstrap/js/distpicker.css">
<script src="<%=context%>/resources/bootstrap/js/distpicker.min.js"></script>

<style>
    body {
        background: linear-gradient(135deg, #f5f7fa 0%, #e9ecef 100%);
        font-family: 'Segoe UI', 'Roboto', Helvetica, Arial, sans-serif;
    }

    /* 主容器 */
    .order-wrapper {
        max-width: 1400px;
        margin: 0 auto;
        padding: 0 20px;
    }

    .cart .panel {
        border: none;
        border-radius: 24px;
        background: rgba(255, 255, 255, 0.85);
        backdrop-filter: blur(8px);
        box-shadow: 0 8px 32px rgba(0, 0, 0, 0.08);
        margin-bottom: 0;
        height: 100%;
        display: flex;
        flex-direction: column;
    }
    .cart .panel-heading {
        background-color: rgba(255, 255, 255, 0.5);
        border-bottom: 1px solid rgba(0,0,0,0.05);
        padding: 20px 25px;
        font-weight: 600;
        font-size: 18px;
        flex-shrink: 0;
    }
    .cart .panel-heading h4 {
        margin: 0;
        color: #2c3e50;
    }
    .cart .panel-body {
        padding: 25px 30px;
        flex: 1;
        display: flex;
        flex-direction: column;
    }
    .cart .form-control {
        border-radius: 12px;
        border: 1px solid rgba(0,0,0,0.1);
        background: rgba(255,255,255,0.9);
        padding: 10px 12px;
        height: auto;
    }
    .cart .form-control:focus {
        border-color: #0d6efd;
        box-shadow: 0 0 0 3px rgba(13, 110, 253, 0.15);
        background: #fff;
    }
    .cart .control-label {
        font-weight: 500;
        color: #1e2a3e;
        padding-top: 0;
        display: block;
        margin-bottom: 6px;
    }

    /* 商品表格区域 */
    .cart .table-wrapper {
        flex: 1;
        overflow-y: auto;
        overflow-x: hidden;
        border: 1px solid #e9ecef;
        border-radius: 14px;
        max-height: 220px;
    }
    .cart .table {
        margin-bottom: 0;
        width: 100%;
    }
    .cart .table th {
        background-color: #f1f3f5;
        border-bottom: 1px solid #dee2e6;
        color: #1e2a3e;
        font-weight: 600;
        padding: 14px 12px;
        position: sticky;
        top: 0;
        z-index: 10;
        white-space: nowrap;
    }
    .cart .table td {
        vertical-align: middle !important;
        padding: 16px 12px;
        border-top: 1px solid #f0f0f0;
    }
    .cart .table td:first-child {
        min-width: 180px;
    }

    .cart .goods-info {
        display: flex;
        align-items: center;
        gap: 12px;
    }
    .cart .goods-info img {
        border-radius: 12px;
        object-fit: cover;
        width: 55px;
        height: 55px;
        flex-shrink: 0;
    }
    .cart .goods-info span {
        font-weight: 500;
        color: #2c3e50;
        font-size: 14px;
    }

    @media (max-width: 991px) {
        .order-row {
            flex-direction: column;
        }
        .order-col {
            width: 100% !important;
            margin-bottom: 24px;
        }
        .cart .table-wrapper {
            max-height: 300px;
        }
    }

    .quantity-input {
        width: 80px;
        text-align: center;
        border-radius: 30px;
        display: inline-block;
        padding: 6px 8px;
    }

    /* 底部操作栏 */
    .cart-footer {
        display: flex;
        justify-content: space-between;
        align-items: center;
        flex-wrap: wrap;
        gap: 15px;
        margin-top: 24px;
        padding: 20px 30px;
        background: rgba(255, 255, 255, 0.9);
        border-radius: 24px;
        box-shadow: 0 8px 32px rgba(0, 0, 0, 0.08);
        backdrop-filter: blur(8px);
    }
    .cart-footer-left {
        flex: 0 0 auto;
    }
    .cart-footer-right {
        display: flex;
        align-items: center;
        gap: 20px;
        flex-wrap: wrap;
        justify-content: flex-end;
    }
    .total-price {
        font-size: 28px;
        font-weight: 700;
        color: #0d6efd;
    }
    .total-label {
        font-size: 16px;
        font-weight: 600;
        color: #1e2a3e;
        margin: 0;
    }

    .btn-primary {
        background: #0d6efd;
        border: none;
        border-radius: 40px;
        padding: 14px 36px;
        font-weight: 500;
        transition: transform 0.2s;
        font-size: 16px;
    }
    .btn-primary:hover {
        background: #0b5ed7;
        transform: translateY(-2px);
    }
    .btn-default {
        background: #fff;
        border: 1px solid #ced4da;
        border-radius: 40px;
        padding: 14px 28px;
        color: #495057;
        font-size: 16px;
    }
    .btn-default:hover {
        background: #f8f9fa;
        border-color: #adb5bd;
    }

    #distpicker .row > div {
        padding-right: 8px;
        padding-left: 8px;
    }
    #distpicker select {
        cursor: pointer;
        background: rgba(255,255,255,0.9);
    }

    a {
        text-decoration: none;
    }
    a:hover {
        text-decoration: underline;
    }

    .empty-cart td {
        padding: 40px !important;
        text-align: center;
        color: #6c757d;
    }

    /* 左右分栏布局 - 关键修改：增加间距 */
    .order-row {
        display: flex;
        gap: 40px;          /* 从 24px 增加到 40px */
        margin-bottom: 30px;
    }
    .order-col-left {
        width: 42%;         /* 稍微调整比例 */
        min-width: 400px;
        padding-right: 10px; /* 右侧内边距 */
    }
    .order-col-right {
        width: 58%;
        flex: 1;
        padding-left: 10px;  /* 左侧内边距 */
    }

    /* 滚动条美化 */
    .table-wrapper::-webkit-scrollbar {
        width: 6px;
    }
    .table-wrapper::-webkit-scrollbar-track {
        background: #f1f3f5;
        border-radius: 3px;
    }
    .table-wrapper::-webkit-scrollbar-thumb {
        background: #ced4da;
        border-radius: 3px;
    }
    .table-wrapper::-webkit-scrollbar-thumb:hover {
        background: #adb5bd;
    }
</style>

<div class="container" style="margin-top: 30px; margin-bottom: 60px;">
    <div class="order-wrapper">
        <div class="cart">
            <form class="form-horizontal" method="post" action="<%=context %>/account/order/order" id="orderForm">

                <div class="order-row">

                    <!-- 左侧：收货地址 -->
                    <div class="order-col-left">
                        <div class="panel panel-default">
                            <div class="panel-heading">
                                <h4><i class="fa fa-map-marker" style="margin-right: 8px;"></i> 收货地址</h4>
                            </div>
                            <div class="panel-body">
                                <div class="row">
                                    <div class="col-sm-6">
                                        <div class="form-group">
                                            <label class="control-label">收货人 <span style="color:red;">*</span></label>
                                            <input type="text" class="form-control" name="receiverName" placeholder="请输入收货人姓名" />
                                        </div>
                                    </div>
                                    <div class="col-sm-6">
                                        <div class="form-group">
                                            <label class="control-label">联系电话 <span style="color:red;">*</span></label>
                                            <input type="text" class="form-control" name="receiverPhone" placeholder="请输入手机号码" />
                                        </div>
                                    </div>
                                </div>
                                <div class="form-group">
                                    <label class="control-label">所在地区 <span style="color:red;">*</span></label>
                                    <div id="distpicker">
                                        <div class="row">
                                            <div class="col-sm-4">
                                                <select class="form-control" name="province"></select>
                                            </div>
                                            <div class="col-sm-4">
                                                <select class="form-control" name="city"></select>
                                            </div>
                                            <div class="col-sm-4">
                                                <select class="form-control" name="district"></select>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                                <div class="form-group">
                                    <label class="control-label">详细地址 <span style="color:red;">*</span></label>
                                    <input type="text" class="form-control" name="detailAddress" placeholder="街道、门牌号等详细信息" />
                                </div>
                                <input type="hidden" name="receiverRegion" id="receiverRegion" />
                            </div>
                        </div>
                    </div>

                    <!-- 右侧：商品清单 -->
                    <div class="order-col-right">
                        <div class="panel panel-default">
                            <div class="panel-heading">
                                <h4><i class="fa fa-shopping-cart" style="margin-right: 8px;"></i> 确认商品信息</h4>
                            </div>
                            <div class="panel-body" style="padding: 20px 25px;">
                                <div class="table-wrapper">
                                    <table class="table table-hover">
                                        <thead>
                                        <tr>
                                            <th>商品</th>
                                            <th style="width: 100px;">单价</th>
                                            <th style="width: 100px;">数量</th>
                                            <th style="width: 100px;">小计</th>
                                        </tr>
                                        </thead>
                                        <tbody>
                                        <c:forEach items="${list}" var="scar">
                                            <tr>
                                                <td>
                                                    <div class="goods-info">
                                                        <img src="<%=context %>/upload/${scar.gdImage}" alt="${scar.gdName}" />
                                                        <span>${scar.gdName}</span>
                                                    </div>
                                                    <input type="hidden" name="gdID" value="${scar.gdID}" />
                                                </td>
                                                <td>¥ <span class="Price">${scar.gdPrice}</span></td>
                                                <td>
                                                    <input type="text" class="form-control quantity-input"
                                                           name="scNum" value="${scar.scNum != null ? scar.scNum : 1}"
                                                           data-price="${scar.gdPrice}" />
                                                </td>
                                                <td>¥ <span class="subtotal">${(scar.scNum != null ? scar.scNum : 1) * scar.gdPrice}</span></td>
                                            </tr>
                                        </c:forEach>
                                        <c:if test="${empty list}">
                                            <tr class="empty-cart">
                                                <td colspan="4">
                                                    购物车空空如也，<<a href="<%=context %>/list">去逛逛</a>
                                                </td>
                                            </tr>
                                        </c:if>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>

                </div>

                <!-- 底部按钮和总价 -->
                <div class="cart-footer">
                    <div class="cart-footer-left">
                        <a href="<%=context %>/account/cart/list" class="btn btn-default btn-lg">
                            <i class="fa fa-arrow-left"></i> 返回购物车
                        </a>
                    </div>
                    <div class="cart-footer-right">
                        <span class="total-label">总价：</span>
                        <span class="total-price">¥ <span class="total">0.00</span></span>
                        <input type="hidden" name="oTotal" value="" />
                        <button type="submit" class="btn btn-primary btn-lg">
                            提交订单 <i class="fa fa-check"></i>
                        </button>
                    </div>
                </div>

            </form>
        </div>
    </div>
</div>

<<jsp:include page="../../common/bottom.jsp"></jsp:include>

<script type="text/javascript">
    $(function() {
        if ($.fn.distpicker) {
            $('#distpicker').distpicker({
                autoSelect: false,
                province: '---请选择省 ----',
                city: '-- 请选择市 ----',
                district: '-- 请选择区/县 ----'
            });
        } else {
            $('#distpicker select').html('<option>请选择</option>');
            alert('地址选择器加载失败，请刷新页面');
        }

        computeTotal();

        $(document).on('input', '.quantity-input', function() {
            var val = $(this).val().replace(/[^\d]/g, '');
            if (val === '' || parseInt(val) < 1) val = 1;
            $(this).val(val);
            computeTotal();
        });

        $('#orderForm').on('submit', function(e) {
            var province = $('select[name="province"] option:selected').text();
            var city = $('select[name="city"] option:selected').text();
            var district = $('select[name="district"] option:selected').text();

            if (province.indexOf('请选择') !== -1 || city.indexOf('请选择') !== -1 || district.indexOf('请选择') !== -1) {
                alert('请完整选择所在地区（省/市/区）');
                e.preventDefault();
                return false;
            }
            var detail = $('input[name="receiverAddress"]').val().trim();
            if (detail === '') {
                alert('请填写详细地址');
                e.preventDefault();
                return false;
            }
            $('#receiverRegion').val(province + ' ' + city + ' ' + district);
            return true;
        });

        if ($.fn.bootstrapValidator) {
            $('#orderForm').bootstrapValidator({
                feedbackIcons: {
                    valid: 'glyphicon glyphicon-ok',
                    invalid: 'glyphicon glyphicon-remove',
                    validating: 'glyphicon glyphicon-refresh'
                },
                container: 'tooltip',
                fields: {
                    receiverName: {
                        validators: {
                            notEmpty: { message: '收货人姓名不能为空' },
                            stringLength: { max: 50, message: '姓名不能超过50个字符' }
                        }
                    },
                    receiverPhone: {
                        validators: {
                            notEmpty: { message: '联系电话不能为空' },
                            regexp: {
                                regexp: /^1[3-9]\d{9}$/,
                                message: '请输入有效的11位手机号码'
                            }
                        }
                    },
                    detailAddress: {
                        validators: {
                            notEmpty: { message: '详细地址不能为空' },
                            stringLength: { max: 200, message: '地址信息过长' }
                        }
                    }
                }
            });
        }
    });

    function computeTotal() {
        var total = 0.00;
        $('.quantity-input').each(function() {
            var $row = $(this).closest('tr');
            var price = parseFloat($row.find('.Price').text()) || 0;
            var num = parseInt($(this).val()) || 1;
            if (num < 1) num = 1;
            var subtotal = price * num;
            $row.find('.subtotal').text(subtotal.toFixed(2));
            total += subtotal;
        });
        $('.total').text(total.toFixed(2));
        $("input[name='oTotal']").val(total.toFixed(2));
    }
</script>
</body>
</html>