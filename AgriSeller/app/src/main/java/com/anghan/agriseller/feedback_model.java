package com.anghan.agriseller;

public class feedback_model {
    String userid,productid,orderid,ratting,desc,reviewdate;

    public feedback_model(String userid, String productid, String orderid, String ratting, String desc, String reviewdate) {
        this.userid = userid;
        this.productid = productid;
        this.orderid = orderid;
        this.ratting = ratting;
        this.desc = desc;
        this.reviewdate = reviewdate;
    }

    public feedback_model() {
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getProductid() {
        return productid;
    }

    public void setProductid(String productid) {
        this.productid = productid;
    }

    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public String getRatting() {
        return ratting;
    }

    public void setRatting(String ratting) {
        this.ratting = ratting;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getReviewdate() {
        return reviewdate;
    }

    public void setReviewdate(String reviewdate) {
        this.reviewdate = reviewdate;
    }
}
