package com.anghan.agrimaster;

public class Model_brand {
    String brandid,brandname,status;

    public Model_brand(String brandid, String brandname) {
        this.brandid = brandid;
        this.brandname = brandname;
        this.status="Active";
    }

    public Model_brand(String brandid, String brandname, String status) {
        this.brandid = brandid;
        this.brandname = brandname;
        this.status = status;
    }

    public Model_brand() {
    }

    public String getBrandid() {
        return brandid;
    }

    public void setBrandid(String brandid) {
        this.brandid = brandid;
    }

    public String getBrandname() {
        return brandname;
    }

    public void setBrandname(String brandname) {
        this.brandname = brandname;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
