package com.anghan.agriscience;

public class Model_User {
    String struid, struname, struprofilepic, strumobile, strusername, strpassword,strdateofbirth,strgender,straddress;
    public Model_User(String struid, String struname, String strumobile, String strusername, String strpassword) {
        this.struid = struid;
        this.struname = struname;
        this.struprofilepic = "https://cdn-icons-png.flaticon.com/512/149/149071.png";
        this.strumobile = strumobile;
        this.strusername = strusername;
        this.strpassword = strpassword;
    }

    public Model_User() {
    }

    public Model_User(String struid, String struname, String struprofilepic, String strumobile, String strusername, String strpassword, String strgender, String straddress) {
        this.struid = struid;
        this.struname = struname;
        this.struprofilepic = struprofilepic;
        this.strumobile = strumobile;
        this.strusername = strusername;
        this.strpassword = strpassword;
        this.strgender = strgender;
        this.straddress = straddress;
    }

    public Model_User(String struid, String struname, String struprofilepic, String strumobile, String strusername, String strpassword) {
        this.struid = struid;
        this.struname = struname;
        this.struprofilepic = struprofilepic;
        this.strumobile = strumobile;
        this.strusername = strusername;
        this.strpassword = strpassword;
    }


    public Model_User(String struid, String struname, String struprofilepic, String strumobile, String strusername, String strpassword, String strdateofbirth, String strgender, String straddress) {
        this.struid = struid;
        this.struname = struname;
        this.struprofilepic = struprofilepic;
        this.strumobile = strumobile;
        this.strusername = strusername;
        this.strpassword = strpassword;
        this.strdateofbirth = strdateofbirth;
        this.strgender = strgender;
        this.straddress = straddress;
    }

    public String getStrdateofbirth() {
        return strdateofbirth;
    }

    public void setStrdateofbirth(String strdateofbirth) {
        this.strdateofbirth = strdateofbirth;
    }

    public String getStrgender() {
        return strgender;
    }

    public void setStrgender(String strgender) {
        this.strgender = strgender;
    }

    public String getStraddress() {
        return straddress;
    }

    public void setStraddress(String straddress) {
        this.straddress = straddress;
    }

    public String getStruid() {
        return struid;
    }

    public void setStruid(String struid) {
        this.struid = struid;
    }

    public String getStruname() {
        return struname;
    }

    public void setStruname(String struname) {
        this.struname = struname;
    }

    public String getStruprofilepic() {
        return struprofilepic;
    }

    public void setStruprofilepic(String struprofilepic) {
        this.struprofilepic = struprofilepic;
    }

    public String getStrumobile() {
        return strumobile;
    }

    public void setStrumobile(String strumobile) {
        this.strumobile = strumobile;
    }

    public String getStrusername() {
        return strusername;
    }

    public void setStrusername(String strusername) {
        this.strusername = strusername;
    }

    public String getStrpassword() {
        return strpassword;
    }

    public void setStrpassword(String strpassword) {
        this.strpassword = strpassword;
    }
}
