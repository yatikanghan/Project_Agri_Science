package com.anghan.agriscience;

public class Comment_model {
    String uid,emailid,commenttext,commentdate;

    public Comment_model(String uid, String emailid, String commenttext, String commentdate) {
        this.uid = uid;
        this.emailid = emailid;
        this.commenttext = commenttext;
        this.commentdate = commentdate;
    }

    public Comment_model() {
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getEmailid() {
        return emailid;
    }

    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }

    public String getCommenttext() {
        return commenttext;
    }

    public void setCommenttext(String commenttext) {
        this.commenttext = commenttext;
    }

    public String getCommentdate() {
        return commentdate;
    }

    public void setCommentdate(String commentdate) {
        this.commentdate = commentdate;
    }

}
