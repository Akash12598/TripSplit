package com.example.demo.Entity;

import java.time.LocalDate;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Trips
{
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(nullable=false)
	private String title;
	@Column(nullable=false)
	private String origincity;
	@Column(nullable=false)
	private String destination;
	@Column(nullable=false)
	private LocalDate startdt;
	private LocalDate enddt;
	@Column(nullable=false)
	private String transport;
	@Column(nullable=false)
	private String grouptype;
	@Column(nullable=false)
	private int groupsize;
	@Column(nullable=false)
	private Long budget;
	@Column(nullable=false)
	private String description;
	
	private String imageurl;
	private String dayplan;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getOrigincity() {
		return origincity;
	}
	public void setOrigincity(String origincity) {
		this.origincity = origincity;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public LocalDate getStartdt() {
		return startdt;
	}
	public void setStartdt(LocalDate startdt) {
		this.startdt = startdt;
	}
	public LocalDate getEnddt() {
		return enddt;
	}
	public void setEnddt(LocalDate enddt) {
		this.enddt = enddt;
	}
	public String getTransport() {
		return transport;
	}
	public void setTransport(String transport) {
		this.transport = transport;
	}
	public String getGrouptype() {
		return grouptype;
	}
	public void setGrouptype(String grouptype) {
		this.grouptype = grouptype;
	}
	public int getGroupsize() {
		return groupsize;
	}
	public void setGroupsize(int groupsize) {
		this.groupsize = groupsize;
	}
	public Long getBudget() {
		return budget;
	}
	public void setBudget(Long budget) {
		this.budget = budget;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImageurl() {
		return imageurl;
	}
	public void setImageurl(String imageurl) {
		this.imageurl = imageurl;
	}
	public String getDayplan() {
		return dayplan;
	}
	public void setDayplan(String dayplan) {
		this.dayplan = dayplan;
	}
	@Override
	public String toString() {
		return "Trips [id=" + id + ", title=" + title + ", origincity=" + origincity + ", destination=" + destination
				+ ", startdt=" + startdt + ", enddt=" + enddt + ", transport=" + transport + ", grouptype=" + grouptype
				+ ", groupsize=" + groupsize + ", budget=" + budget + ", description=" + description + ", imageurl="
				+ imageurl + ", dayplan=" + dayplan + "]";
	}
}
