package com.anghan.agriscience;

public class Model_registerseller {
    String seller_request_id,sellerstorename,sellername,sellermobilenumber,selleremailaddress,sellerpassword,selleraddress,sellerdob,sellergender,sellergstno,sellerbankname,selleraccountnumber,sellerifsccode,sellerupiid;

    public Model_registerseller(String seller_request_id, String sellerstorename, String sellername, String sellermobilenumber, String selleremailaddress, String sellerpassword, String selleraddress, String sellerdob, String sellergender, String sellergstno, String sellerbankname, String selleraccountnumber, String sellerifsccode, String sellerupiid) {
        this.seller_request_id = seller_request_id;
        this.sellerstorename = sellerstorename;
        this.sellername = sellername;
        this.sellermobilenumber = sellermobilenumber;
        this.selleremailaddress = selleremailaddress;
        this.sellerpassword = sellerpassword;
        this.selleraddress = selleraddress;
        this.sellerdob = sellerdob;
        this.sellergender = sellergender;
        this.sellergstno = sellergstno;
        this.sellerbankname = sellerbankname;
        this.selleraccountnumber = selleraccountnumber;
        this.sellerifsccode = sellerifsccode;
        this.sellerupiid = sellerupiid;
    }

    public Model_registerseller() {
    }
    String seller_status="Pending";
    public String getSeller_status() {
        return seller_status;
    }

    public void setSeller_status(String seller_status) {
        this.seller_status = seller_status;
    }

    public String getSeller_request_id() {
        return seller_request_id;
    }

    public void setSeller_request_id(String seller_request_id) {
        this.seller_request_id = seller_request_id;
    }

    public String getSellerstorename() {
        return sellerstorename;
    }

    public void setSellerstorename(String sellerstorename) {
        this.sellerstorename = sellerstorename;
    }

    public String getSellername() {
        return sellername;
    }

    public void setSellername(String sellername) {
        this.sellername = sellername;
    }

    public String getSellermobilenumber() {
        return sellermobilenumber;
    }

    public void setSellermobilenumber(String sellermobilenumber) {
        this.sellermobilenumber = sellermobilenumber;
    }

    public String getSelleremailaddress() {
        return selleremailaddress;
    }

    public void setSelleremailaddress(String selleremailaddress) {
        this.selleremailaddress = selleremailaddress;
    }

    public String getSellerpassword() {
        return sellerpassword;
    }

    public void setSellerpassword(String sellerpassword) {
        this.sellerpassword = sellerpassword;
    }

    public String getSelleraddress() {
        return selleraddress;
    }

    public void setSelleraddress(String selleraddress) {
        this.selleraddress = selleraddress;
    }

    public String getSellerdob() {
        return sellerdob;
    }

    public void setSellerdob(String sellerdob) {
        this.sellerdob = sellerdob;
    }

    public String getSellergender() {
        return sellergender;
    }

    public void setSellergender(String sellergender) {
        this.sellergender = sellergender;
    }

    public String getSellergstno() {
        return sellergstno;
    }

    public void setSellergstno(String sellergstno) {
        this.sellergstno = sellergstno;
    }

    public String getSellerbankname() {
        return sellerbankname;
    }

    public void setSellerbankname(String sellerbankname) {
        this.sellerbankname = sellerbankname;
    }

    public String getSelleraccountnumber() {
        return selleraccountnumber;
    }

    public void setSelleraccountnumber(String selleraccountnumber) {
        this.selleraccountnumber = selleraccountnumber;
    }

    public String getSellerifsccode() {
        return sellerifsccode;
    }

    public void setSellerifsccode(String sellerifsccode) {
        this.sellerifsccode = sellerifsccode;
    }

    public String getSellerupiid() {
        return sellerupiid;
    }

    public void setSellerupiid(String sellerupiid) {
        this.sellerupiid = sellerupiid;
    }
}
