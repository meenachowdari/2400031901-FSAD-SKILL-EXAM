package com.klef.fsad.exam.hqldemo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="restaurant")
public class Restaurant {
	@Id
	@Column(name="rid")
	private int id;
	@Column(length=100,nullable=false)
	private String name;
	@Column(length=100,nullable=false)
	private String date;
	@Column(nullable=false)
	private boolean status;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Restaurant [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
	}
}
