package com.example.demo.Entity;

import java.sql.Date;
import java.sql.Time;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="OrganizerTrip")
public class Organizer
{
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	@Column(nullable=false,length=100)
	private String title;
	@Column(nullable=false)
	private String origincity;
	@Column(nullable=false)
	private String destination;
	@Column(nullable=false)
	private Date startdt;
	private Date enddt;
	@Column(nullable=false)
	private String organizerName;
	@Column(nullable=false)
	private String contactNumber;
	@Column(nullable=false)
	private String transport;
	@Column(nullable=false)
	private String pickuppoint;
	@Column(nullable=false)
	private Time departuretime;
	@Column(nullable=false)
	private String hotelname;
	@Column(nullable=false)
	private String roomtype;
	@Column(nullable=false)
	private Long totalcost;
	@Column(nullable=false)
	private Long advanceamount;
	@Column(nullable=false)
	private Long maxparticipants;
	@Column(nullable=false)
	private String dayplan;
	@Column(nullable=false)
	private String rules;
	public int getId() {
		return id;
	}
	public void setId(int id) {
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
	public Date getStartdt() {
		return startdt;
	}
	public void setStartdt(Date startdt) {
		this.startdt = startdt;
	}
	public Date getEnddt() {
		return enddt;
	}
	public void setEnddt(Date enddt) {
		this.enddt = enddt;
	}
	public String getOrganizerName() {
		return organizerName;
	}
	public void setOrganizerName(String organizerName) {
		this.organizerName = organizerName;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public String getTransport() {
		return transport;
	}
	public void setTransport(String transport) {
		this.transport = transport;
	}
	public String getPickuppoint() {
		return pickuppoint;
	}
	public void setPickuppoint(String pickuppoint) {
		this.pickuppoint = pickuppoint;
	}
	public Time getDeparturetime() {
		return departuretime;
	}
	public void setDeparturetime(Time departuretime) {
		this.departuretime = departuretime;
	}
	public String getHotelname() {
		return hotelname;
	}
	public void setHotelname(String hotelname) {
		this.hotelname = hotelname;
	}
	public String getRoomtype() {
		return roomtype;
	}
	public void setRoomtype(String roomtype) {
		this.roomtype = roomtype;
	}
	public Long getTotalcost() {
		return totalcost;
	}
	public void setTotalcost(Long totalcost) {
		this.totalcost = totalcost;
	}
	public Long getAdvanceamount() {
		return advanceamount;
	}
	public void setAdvanceamount(Long advanceamount) {
		this.advanceamount = advanceamount;
	}
	public Long getMaxparticipants() {
		return maxparticipants;
	}
	public void setMaxparticipants(Long maxparticipants) {
		this.maxparticipants = maxparticipants;
	}
	public String getDayplan() {
		return dayplan;
	}
	public void setDayplan(String dayplan) {
		this.dayplan = dayplan;
	}
	public String getRules() {
		return rules;
	}
	public void setRules(String rules) {
		this.rules = rules;
	}
	@Override
	public String toString() {
		return "Organizer [id=" + id + ", title=" + title + ", origincity=" + origincity + ", destination="
				+ destination + ", startdt=" + startdt + ", enddt=" + enddt + ", organizerName=" + organizerName
				+ ", contactNumber=" + contactNumber + ", transport=" + transport + ", pickuppoint=" + pickuppoint
				+ ", departuretime=" + departuretime + ", hotelname=" + hotelname + ", roomtype=" + roomtype
				+ ", totalcost=" + totalcost + ", advanceamount=" + advanceamount + ", maxparticipants="
				+ maxparticipants + ", dayplan=" + dayplan + ", rules=" + rules + "]";
	}
	

}
