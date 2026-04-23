package com.niit.session19;

public class Student {
	private String sid;
	private String name;
	private String gender;
	private int batch;
	private int groupLeader;

	public Student(String sid, String name, String gender, int batch, int groupLeader) {
		super();
		this.sid = sid;
		this.name = name;
		this.gender = gender;
		this.batch = batch;
		this.groupLeader = groupLeader;
	}

	public Student() {
		super();
	}

	public String getSid() {
		return sid;
	}

	public void setSid(String sid) {
		this.sid = sid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getBatch() {
		return batch;
	}

	public void setBatch(int batch) {
		this.batch = batch;
	}

	public int getGroupLeader() {
		return groupLeader;
	}

	public void setGroupLeader(int groupLeader) {
		this.groupLeader = groupLeader;
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", gender=" + gender + ", batch=" + batch + ", groupLeader="
				+ groupLeader + "]";
	}

}
