package com.qrkj.model.pojo;

import java.math.BigDecimal;

public class Price {
    private Integer id;

    private String largegroup;

    private String mediumgroup;

    private String smallgroup;

    private String cardno;

    private BigDecimal price;

    private String starttime;

    private String endtime;

    private String bqms;

    private String addtime;

    private String addusername;

    private String uptime;

    private String upusername;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLargegroup() {
        return largegroup;
    }

    public void setLargegroup(String largegroup) {
        this.largegroup = largegroup == null ? null : largegroup.trim();
    }

    public String getMediumgroup() {
        return mediumgroup;
    }

    public void setMediumgroup(String mediumgroup) {
        this.mediumgroup = mediumgroup == null ? null : mediumgroup.trim();
    }

    public String getSmallgroup() {
        return smallgroup;
    }

    public void setSmallgroup(String smallgroup) {
        this.smallgroup = smallgroup == null ? null : smallgroup.trim();
    }

    public String getCardno() {
        return cardno;
    }

    public void setCardno(String cardno) {
        this.cardno = cardno == null ? null : cardno.trim();
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getStarttime() {
        return starttime;
    }

    public void setStarttime(String starttime) {
        this.starttime = starttime == null ? null : starttime.trim();
    }

    public String getEndtime() {
        return endtime;
    }

    public void setEndtime(String endtime) {
        this.endtime = endtime == null ? null : endtime.trim();
    }

    public String getBqms() {
        return bqms;
    }

    public void setBqms(String bqms) {
        this.bqms = bqms == null ? null : bqms.trim();
    }

    public String getAddtime() {
        return addtime;
    }

    public void setAddtime(String addtime) {
        this.addtime = addtime == null ? null : addtime.trim();
    }

    public String getAddusername() {
        return addusername;
    }

    public void setAddusername(String addusername) {
        this.addusername = addusername == null ? null : addusername.trim();
    }

    public String getUptime() {
        return uptime;
    }

    public void setUptime(String uptime) {
        this.uptime = uptime == null ? null : uptime.trim();
    }

    public String getUpusername() {
        return upusername;
    }

    public void setUpusername(String upusername) {
        this.upusername = upusername == null ? null : upusername.trim();
    }
}