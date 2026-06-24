package com.qrkj.model.pojo;

public class Card {
	private Integer id;

	private String cardno;

	private String largegroup;

	private String mediumgroup;

	private String smallgroup;

	private String addtime;

	private String addusername;

	private String uptime;

	private String upusername;

	private String recepient;

	private String supplier;

	private String largename;

	private String mediumname;

	private String smallname;

	public String getLargename() {
		return largename;
	}

	public void setLargename(String largename) {
		this.largename = largename;
	}

	public String getMediumname() {
		return mediumname;
	}

	public void setMediumname(String mediumname) {
		this.mediumname = mediumname;
	}

	public String getSmallname() {
		return smallname;
	}

	public void setSmallname(String smallname) {
		this.smallname = smallname;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCardno() {
		return cardno;
	}

	public void setCardno(String cardno) {
		this.cardno = cardno == null ? null : cardno.trim();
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

	public String getRecepient() {
		return recepient;
	}

	public void setRecepient(String recepient) {
		this.recepient = recepient == null ? null : recepient.trim();
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier == null ? null : supplier.trim();
	}
}