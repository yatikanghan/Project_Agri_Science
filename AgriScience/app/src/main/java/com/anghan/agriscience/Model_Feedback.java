package com.anghan.agriscience;

public class Model_Feedback {
    String struserid,strratingstar, strreview, strfeeddate;

    public Model_Feedback(String struserid, String strratingstar, String strreview, String strfeeddate) {
        this.struserid = struserid;
        this.strratingstar = strratingstar;
        this.strreview = strreview;
        this.strfeeddate = strfeeddate;
    }

    public Model_Feedback() {
    }

    public String getStruserid() {
        return struserid;
    }

    public void setStruserid(String struserid) {
        this.struserid = struserid;
    }

    public String getStrratingstar() {
        return strratingstar;
    }

    public void setStrratingstar(String strratingstar) {
        this.strratingstar = strratingstar;
    }

    public String getStrreview() {
        return strreview;
    }

    public void setStrreview(String strreview) {
        this.strreview = strreview;
    }

    public String getStrfeeddate() {
        return strfeeddate;
    }

    public void setStrfeeddate(String strfeeddate) {
        this.strfeeddate = strfeeddate;
    }
}
