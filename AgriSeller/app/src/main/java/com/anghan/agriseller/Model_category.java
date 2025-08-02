package com.anghan.agriseller;

public class Model_category {
    String categorydid,categoryname,status;

    public Model_category(String categorydid, String categoryname, String status) {
        this.categorydid = categorydid;
        this.categoryname = categoryname;
        this.status = status;
    }

    public Model_category(String categorydid, String categoryname) {
        this.categorydid = categorydid;
        this.categoryname = categoryname;
        this.status="Active";
    }

    public Model_category() {
    }

    public String getCategorydid() {
        return categorydid;
    }

    public void setCategorydid(String categorydid) {
        this.categorydid = categorydid;
    }

    public String getCategoryname() {
        return categoryname;
    }

    public void setCategoryname(String categoryname) {
        this.categoryname = categoryname;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
