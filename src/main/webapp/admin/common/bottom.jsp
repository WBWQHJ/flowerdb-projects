<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>

<footer>
                <hr>
                <p class="pull-right"> 网上花店商城</p>
                <p>欢迎光临！</p>
            </footer>
<script>
    $(document).ready(function() {
        // 监听删除链接点击事件
        $(document).on("click", ".delete-link", function(e) {
            e.preventDefault(); // 阻止默认的页面跳转行为

            var userId = $(this).data("id"); // 获取要删除的用户ID
            var confirmMsg = $(this).data("confirm") || "确定要删除吗？"; // 获取确认提示信息

            // 弹出确认框
            if (confirm(confirmMsg)) {
                // 发送删除请求
                $.ajax({
                    url: $(this).attr("href"), // 获取删除链接的URL
                    method: "POST",
                    data: { id: userId }, // 根据实际情况传递用户ID
                    success: function(response) {
                        // 显示删除成功弹窗
                        $("#delete-success-popup").show();

                        // 跳转到指定页面
                        setTimeout(function() {
                            window.location.href = "adminIndex"; // 根据实际情况指定跳转页面
                        }, 2000); // 2秒后跳转
                    }
                });
            }
        });
    });
</script>


	</body>
</html>