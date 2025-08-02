package com.anghan.agriseller;

public class Model_sellersupport {
    String issue_id,seller_id,issue_type,issue_title,issue_desc,issue_status;
    String reportdate;


    public Model_sellersupport(String issue_id, String seller_id, String issue_type, String issue_title, String issue_desc, String issue_status, String reportdate) {
        this.issue_id = issue_id;
        this.seller_id = seller_id;
        this.issue_type = issue_type;
        this.issue_title = issue_title;
        this.issue_desc = issue_desc;
        this.issue_status = issue_status;
        this.reportdate = reportdate;
    }


    public Model_sellersupport(String issue_id, String seller_id, String issue_type, String issue_title, String issue_desc, String strdate) {
        this.issue_id = issue_id;
        this.seller_id = seller_id;
        this.issue_type = issue_type;
        this.issue_title = issue_title;
        this.issue_desc = issue_desc;
        this.issue_status = "Pending";
        this.reportdate=strdate;
    }

    public Model_sellersupport() {
    }

    public String getReportdate() {
        return reportdate;
    }

    public void setReportdate(String reportdate) {
        this.reportdate = reportdate;
    }

    public String getIssue_id() {
        return issue_id;
    }

    public void setIssue_id(String issue_id) {
        this.issue_id = issue_id;
    }

    public String getSeller_id() {
        return seller_id;
    }

    public void setSeller_id(String seller_id) {
        this.seller_id = seller_id;
    }

    public String getIssue_type() {
        return issue_type;
    }

    public void setIssue_type(String issue_type) {
        this.issue_type = issue_type;
    }

    public String getIssue_title() {
        return issue_title;
    }

    public void setIssue_title(String issue_title) {
        this.issue_title = issue_title;
    }

    public String getIssue_desc() {
        return issue_desc;
    }

    public void setIssue_desc(String issue_desc) {
        this.issue_desc = issue_desc;
    }

    public String getIssue_status() {
        return issue_status;
    }

    public void setIssue_status(String issue_status) {
        this.issue_status = issue_status;
    }
}
