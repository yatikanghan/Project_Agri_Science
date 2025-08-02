package com.anghan.agriscience;

public class Model_Cart {
    String cartid,userid,productid,qty;

    public Model_Cart(String cartid, String userid, String productid, String qty) {
        this.cartid = cartid;
        this.userid = userid;
        this.productid = productid;
        this.qty = qty;
    }

    public Model_Cart() {
    }

    public String getCartid() {
        return cartid;
    }

    public void setCartid(String cartid) {
        this.cartid = cartid;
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

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

}
