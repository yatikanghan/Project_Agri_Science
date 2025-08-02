package com.anghan.agriscience;

public class Model_Order {
    String orderid,userid,sellerid,productid,orderqty,orderamount,addressline1,addressline2,city,state,pincode,date,status,paymenttype,trackingid,sellerpaymentstaus,ordertransactionid;

    public Model_Order() {
    }

    public Model_Order(String orderid, String userid, String sellerid, String productid, String orderqty, String orderamount, String addressline1, String addressline2, String city, String state, String pincode, String date, String status, String paymenttype, String trackingid, String sellerpaymentstaus) {
        this.orderid = orderid;
        this.userid = userid;
        this.sellerid = sellerid;
        this.productid = productid;
        this.orderqty = orderqty;
        this.orderamount = orderamount;
        this.addressline1 = addressline1;
        this.addressline2 = addressline2;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.date = date;
        this.status = status;
        this.paymenttype = paymenttype;
        this.trackingid = trackingid;
        this.sellerpaymentstaus = sellerpaymentstaus;
        this.ordertransactionid="NA";
    }

    public Model_Order(String orderid, String userid, String sellerid, String productid, String orderqty, String orderamount, String addressline1, String addressline2, String city, String state, String pincode, String date, String status, String paymenttype) {
        this.orderid = orderid;
        this.userid = userid;
        this.sellerid = sellerid;
        this.productid = productid;
        this.orderqty = orderqty;
        this.orderamount = orderamount;
        this.addressline1 = addressline1;
        this.addressline2 = addressline2;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.date = date;
        this.status = status;
        this.paymenttype = paymenttype;
        this.ordertransactionid="NA";
    }

    public Model_Order(String orderid, String userid, String sellerid, String productid, String orderqty, String orderamount, String addressline1, String addressline2, String city, String state, String pincode, String date, String status, String paymenttype, String trackingid, String sellerpaymentstaus, String ordertransactionid) {
        this.orderid = orderid;
        this.userid = userid;
        this.sellerid = sellerid;
        this.productid = productid;
        this.orderqty = orderqty;
        this.orderamount = orderamount;
        this.addressline1 = addressline1;
        this.addressline2 = addressline2;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.date = date;
        this.status = status;
        this.paymenttype = paymenttype;
        this.trackingid = trackingid;
        this.sellerpaymentstaus = sellerpaymentstaus;
        this.ordertransactionid = ordertransactionid;
    }

    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getSellerid() {
        return sellerid;
    }

    public void setSellerid(String sellerid) {
        this.sellerid = sellerid;
    }

    public String getProductid() {
        return productid;
    }

    public void setProductid(String productid) {
        this.productid = productid;
    }

    public String getOrderqty() {
        return orderqty;
    }

    public void setOrderqty(String orderqty) {
        this.orderqty = orderqty;
    }

    public String getOrderamount() {
        return orderamount;
    }

    public void setOrderamount(String orderamount) {
        this.orderamount = orderamount;
    }

    public String getAddressline1() {
        return addressline1;
    }

    public void setAddressline1(String addressline1) {
        this.addressline1 = addressline1;
    }

    public String getAddressline2() {
        return addressline2;
    }

    public void setAddressline2(String addressline2) {
        this.addressline2 = addressline2;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymenttype() {
        return paymenttype;
    }

    public void setPaymenttype(String paymenttype) {
        this.paymenttype = paymenttype;
    }

    public String getTrackingid() {
        return trackingid;
    }

    public void setTrackingid(String trackingid) {
        this.trackingid = trackingid;
    }

    public String getSellerpaymentstaus() {
        return sellerpaymentstaus;
    }

    public void setSellerpaymentstaus(String sellerpaymentstaus) {
        this.sellerpaymentstaus = sellerpaymentstaus;
    }

    public String getOrdertransactionid() {
        return ordertransactionid;
    }

    public void setOrdertransactionid(String ordertransactionid) {
        this.ordertransactionid = ordertransactionid;
    }
}
