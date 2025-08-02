package com.anghan.agrimaster;

public class Model_admin {
    String adminid,adminname,adminemailid,adminpassword;

    public Model_admin(String adminid, String adminname, String adminemailid, String adminpassword) {
        this.adminid = adminid;
        this.adminname = adminname;
        this.adminemailid = adminemailid;
        this.adminpassword = adminpassword;
    }

    public Model_admin() {
    }

    public String getAdminid() {
        return adminid;
    }

    public void setAdminid(String adminid) {
        this.adminid = adminid;
    }

    public String getAdminname() {
        return adminname;
    }

    public void setAdminname(String adminname) {
        this.adminname = adminname;
    }

    public String getAdminemailid() {
        return adminemailid;
    }

    public void setAdminemailid(String adminemailid) {
        this.adminemailid = adminemailid;
    }

    public String getAdminpassword() {
        return adminpassword;
    }

    public void setAdminpassword(String adminpassword) {
        this.adminpassword = adminpassword;
    }
}
