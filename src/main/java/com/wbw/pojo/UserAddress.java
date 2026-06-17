package com.wbw.pojo;



import java.io.Serializable;
import java.util.Date;

/**
 * 用户收货地址实体类
 * 对应表名：user_address
 */
public class UserAddress  {

    private Integer id;                 // 地址ID
    private Integer userId;             // 用户ID（关联user.uID）
    private String receiverName;        // 收货人姓名
    private String receiverPhone;       // 联系电话
    private String province;            // 省
    private String city;                // 市
    private String district;            // 区/县
    private String detailAddress;       // 详细地址
    private Integer isDefault;          // 是否默认地址（0-否，1-是）
    private Date createTime;            // 创建时间
    private Date updateTime;            // 更新时间

    // 可选：关联的用户对象（非数据库字段，用于联查）
    // private User user;

    // -------------------- 无参构造 --------------------
    public UserAddress() {
    }

    // -------------------- 全参构造（可选） --------------------
    public UserAddress(Integer id, Integer userId, String receiverName, String receiverPhone,
                       String province, String city, String district, String detailAddress,
                       Integer isDefault, Date createTime, Date updateTime) {
        this.id = id;
        this.userId = userId;
        this.receiverName = receiverName;
        this.receiverPhone = receiverPhone;
        this.province = province;
        this.city = city;
        this.district = district;
        this.detailAddress = detailAddress;
        this.isDefault = isDefault;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    // -------------------- getter / setter --------------------
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceiverPhone() {
        return receiverPhone;
    }

    public void setReceiverPhone(String receiverPhone) {
        this.receiverPhone = receiverPhone;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getDetailAddress() {
        return detailAddress;
    }

    public void setDetailAddress(String detailAddress) {
        this.detailAddress = detailAddress;
    }

    public Integer getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(Integer isDefault) {
        this.isDefault = isDefault;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    // -------------------- toString（便于调试） --------------------
    @Override
    public String toString() {
        return "UserAddress{" +
                "id=" + id +
                ", userId=" + userId +
                ", receiverName='" + receiverName + '\'' +
                ", receiverPhone='" + receiverPhone + '\'' +
                ", province='" + province + '\'' +
                ", city='" + city + '\'' +
                ", district='" + district + '\'' +
                ", detailAddress='" + detailAddress + '\'' +
                ", isDefault=" + isDefault +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}