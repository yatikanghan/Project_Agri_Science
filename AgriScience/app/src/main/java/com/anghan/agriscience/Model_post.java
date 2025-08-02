package com.anghan.agriscience;

public class Model_post {
    String postid,posttitle,postimgurl,postdate,postsource,postdesc,poststatus;
    Like_model postlike;
    Comment_model postcomment;

    public Model_post(String postid, String posttitle, String postimgurl, String postdate, String postsource, String postdesc, String poststatus, Like_model postlike, Comment_model postcomment) {
        this.postid = postid;
        this.posttitle = posttitle;
        this.postimgurl = postimgurl;
        this.postdate = postdate;
        this.postsource = postsource;
        this.postdesc = postdesc;
        this.poststatus = poststatus;
        this.postlike = postlike;
        this.postcomment = postcomment;
    }

    public Model_post(String postid, String posttitle, String postimgurl, String postdate, String postsource, String postdesc, String poststatus) {
        this.postid = postid;
        this.posttitle = posttitle;
        this.postimgurl = postimgurl;
        this.postdate = postdate;
        this.postsource = postsource;
        this.postdesc = postdesc;
        this.poststatus = poststatus;
    }

    public Model_post() {
    }

    public String getPostid() {
        return postid;
    }

    public void setPostid(String postid) {
        this.postid = postid;
    }

    public String getPosttitle() {
        return posttitle;
    }

    public void setPosttitle(String posttitle) {
        this.posttitle = posttitle;
    }

    public String getPostimgurl() {
        return postimgurl;
    }

    public void setPostimgurl(String postimgurl) {
        this.postimgurl = postimgurl;
    }

    public String getPostdate() {
        return postdate;
    }

    public void setPostdate(String postdate) {
        this.postdate = postdate;
    }

    public String getPostsource() {
        return postsource;
    }

    public void setPostsource(String postsource) {
        this.postsource = postsource;
    }

    public String getPostdesc() {
        return postdesc;
    }

    public void setPostdesc(String postdesc) {
        this.postdesc = postdesc;
    }

    public Like_model getPostlike() {
        return postlike;
    }

    public void setPostlike(Like_model postlike) {
        this.postlike = postlike;
    }

    public Comment_model getPostcomment() {
        return postcomment;
    }

    public void setPostcomment(Comment_model postcomment) {
        this.postcomment = postcomment;
    }

    public String getPoststatus() {
        return poststatus;
    }

    public void setPoststatus(String poststatus) {
        this.poststatus = poststatus;
    }

}
