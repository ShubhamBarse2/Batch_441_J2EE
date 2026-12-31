package com.tka;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Mobile {

	@Id
	private int mobid;
	private String mobName;
	private String model;
	private String storage;

	public Mobile() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Mobile(int mobid, String mobName, String model, String storage) {
		super();
		this.mobid = mobid;
		this.mobName = mobName;
		this.model = model;
		this.storage = storage;
	}

	public int getMobid() {
		return mobid;
	}

	public void setMobid(int mobid) {
		this.mobid = mobid;
	}

	public String getMobName() {
		return mobName;
	}

	public void setMobName(String mobName) {
		this.mobName = mobName;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getStorage() {
		return storage;
	}

	public void setStorage(String storage) {
		this.storage = storage;
	}

	@Override
	public String toString() {
		return "Mobile [mobid=" + mobid + ", mobName=" + mobName + ", model=" + model + ", storage=" + storage + "]";
	}

}
