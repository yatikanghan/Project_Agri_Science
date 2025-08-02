package com.anghan.agriscience;

public class Model_product {
    String productid, sellerid,productname,productimage,productcategory,brandname,productstock,productmrp,sellingprice,productdesc,product_status;
    feedback_model feedback;
    String stravgrate;


    public Model_product(String productid, String sellerid, String productname, String productimage, String productcategory, String brandname, String productstock, String productmrp, String sellingprice, String productdesc, String product_status, feedback_model feedback, String stravgrate) {
        this.productid = productid;
        this.sellerid = sellerid;
        this.productname = productname;
        this.productimage = productimage;
        this.productcategory = productcategory;
        this.brandname = brandname;
        this.productstock = productstock;
        this.productmrp = productmrp;
        this.sellingprice = sellingprice;
        this.productdesc = productdesc;
        this.product_status = product_status;
        this.feedback = feedback;
        this.stravgrate = stravgrate;
    }
    public Model_product(String productid, String sellerid, String productname, String productimage, String productcategory, String brandname, String productstock, String productmrp, String sellingprice, String productdesc) {
        this.productid = productid;
        this.sellerid = sellerid;
        this.productname = productname;
        this.productimage = productimage;
        this.productcategory = productcategory;
        this.brandname = brandname;
        this.productstock = productstock;
        this.productmrp = productmrp;
        this.sellingprice = sellingprice;
        this.productdesc = productdesc;
        this.product_status = "Pending for Approval";
//        this.feedback = new feedback_model();
        this.stravgrate = "0";
    }



    public Model_product() {
    }

    public String getProductid() {
        return productid;
    }

    public void setProductid(String productid) {
        this.productid = productid;
    }

    public String getSellerid() {
        return sellerid;
    }

    public void setSellerid(String sellerid) {
        this.sellerid = sellerid;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public String getProductimage() {
        return productimage;
    }

    public void setProductimage(String productimage) {
        this.productimage = productimage;
    }

    public String getProductcategory() {
        return productcategory;
    }

    public void setProductcategory(String productcategory) {
        this.productcategory = productcategory;
    }

    public String getBrandname() {
        return brandname;
    }

    public void setBrandname(String brandname) {
        this.brandname = brandname;
    }

    public String getProductstock() {
        return productstock;
    }

    public void setProductstock(String productstock) {
        this.productstock = productstock;
    }

    public String getProductmrp() {
        return productmrp;
    }

    public void setProductmrp(String productmrp) {
        this.productmrp = productmrp;
    }

    public String getSellingprice() {
        return sellingprice;
    }

    public void setSellingprice(String sellingprice) {
        this.sellingprice = sellingprice;
    }

    public String getProductdesc() {
        return productdesc;
    }

    public void setProductdesc(String productdesc) {
        this.productdesc = productdesc;
    }

    public String getProduct_status() {
        return product_status;
    }

    public void setProduct_status(String product_status) {
        this.product_status = product_status;
    }

    public feedback_model getFeedback() {
        return feedback;
    }

    public void setFeedback(feedback_model feedback) {
        this.feedback = feedback;
    }

    public String getStravgrate() {
        return stravgrate;
    }

    public void setStravgrate(String stravgrate) {
        this.stravgrate = stravgrate;
    }
}
