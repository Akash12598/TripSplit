package com.example.demo.Entity;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;


@Entity
@Table(name = "trips")
public class Trips
{

    @Id
    private String tripId;

    @Column(name = "created_by_user_id")
    private String createdByUserId;

    @ManyToOne
    @JoinColumn(name = "created_by_user_id", referencedColumnName = "user_id", insertable = false, updatable = false)
    private Users createdByUser;

    private String tripType;

    private String title;

    private String originCity;

    private String originState;

    private String destinationCity;

    private String destinationState;

    private String destinationCountry;

    private Date startDate;

    private Date endDate;

    private String isDateOnHold;

    private int durationDays;

    private String transportMode;

    private String allowedGender;

    private Long estimatedBudgetPerPerson;

    private int maxPerson;

    private String description;

    private String coverImageUrl;

    private String tripStatus;

    private int currentMemberCount;

    private int remainingSpots;

    private String visibility;

    private LocalDateTime createdAt;

    private LocalDateTime deletedAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void generateIds()
    {
        if(this.tripId == null)
        {
            this.tripId = "TI-" +

                    UUID.randomUUID()
                    .toString()
                    .replace("-", "")
                    .substring(0, 8)
                    .toUpperCase();
        }

        this.createdAt = LocalDateTime.now();
    }

	public String getTripId() {
		return tripId;
	}

	public void setTripId(String tripId) {
		this.tripId = tripId;
	}

	public String getCreatedByUserId() {
		return createdByUserId;
	}

	public void setCreatedByUserId(String createdByUserId) {
		this.createdByUserId = createdByUserId;
	}

	public Users getCreatedByUser() {
		return createdByUser;
	}

	public void setCreatedByUser(Users createdByUser) {
		this.createdByUser = createdByUser;
	}

	public String getTripType() {
		return tripType;
	}

	public void setTripType(String tripType) {
		this.tripType = tripType;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getOriginCity() {
		return originCity;
	}

	public void setOriginCity(String originCity) {
		this.originCity = originCity;
	}

	public String getOriginState() {
		return originState;
	}

	public void setOriginState(String originState) {
		this.originState = originState;
	}

	public String getDestinationCity() {
		return destinationCity;
	}

	public void setDestinationCity(String destinationCity) {
		this.destinationCity = destinationCity;
	}

	public String getDestinationState() {
		return destinationState;
	}

	public void setDestinationState(String destinationState) {
		this.destinationState = destinationState;
	}

	public String getDestinationCountry() {
		return destinationCountry;
	}

	public void setDestinationCountry(String destinationCountry) {
		this.destinationCountry = destinationCountry;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getIsDateOnHold() {
		return isDateOnHold;
	}

	public void setIsDateOnHold(String isDateOnHold) {
		this.isDateOnHold = isDateOnHold;
	}

	public int getDurationDays() {
		return durationDays;
	}

	public void setDurationDays(int durationDays) {
		this.durationDays = durationDays;
	}

	public String getTransportMode() {
		return transportMode;
	}

	public void setTransportMode(String transportMode) {
		this.transportMode = transportMode;
	}

	public String getAllowedGender() {
		return allowedGender;
	}

	public void setAllowedGender(String allowedGender) {
		this.allowedGender = allowedGender;
	}

	public Long getEstimatedBudgetPerPerson() {
		return estimatedBudgetPerPerson;
	}

	public void setEstimatedBudgetPerPerson(Long estimatedBudgetPerPerson) {
		this.estimatedBudgetPerPerson = estimatedBudgetPerPerson;
	}

	public int getMaxPerson() {
		return maxPerson;
	}

	public void setMaxPerson(int maxPerson) {
		this.maxPerson = maxPerson;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCoverImageUrl() {
		return coverImageUrl;
	}

	public void setCoverImageUrl(String coverImageUrl) {
		this.coverImageUrl = coverImageUrl;
	}

	public String getTripStatus() {
		return tripStatus;
	}

	public void setTripStatus(String tripStatus) {
		this.tripStatus = tripStatus;
	}

	public int getCurrentMemberCount() {
		return currentMemberCount;
	}

	public void setCurrentMemberCount(int currentMemberCount) {
		this.currentMemberCount = currentMemberCount;
	}

	public int getRemainingSpots() {
		return remainingSpots;
	}

	public void setRemainingSpots(int remainingSpots) {
		this.remainingSpots = remainingSpots;
	}

	public String getVisibility() {
		return visibility;
	}

	public void setVisibility(String visibility) {
		this.visibility = visibility;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getDeletedAt() {
		return deletedAt;
	}

	public void setDeletedAt(LocalDateTime deletedAt) {
		this.deletedAt = deletedAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	@Override
	public String toString() {
		return "Trips [tripId=" + tripId + ", createdByUserId=" + createdByUserId + ", tripType=" + tripType
				+ ", title=" + title + ", originCity=" + originCity + ", originState=" + originState
				+ ", destinationCity=" + destinationCity + ", destinationState=" + destinationState
				+ ", destinationCountry=" + destinationCountry + ", startDate=" + startDate + ", endDate=" + endDate
				+ ", isDateOnHold=" + isDateOnHold + ", durationDays=" + durationDays + ", transportMode="
				+ transportMode + ", allowedGender=" + allowedGender + ", estimatedBudgetPerPerson="
				+ estimatedBudgetPerPerson + ", maxPerson=" + maxPerson + ", description=" + description
				+ ", coverImageUrl=" + coverImageUrl + ", tripStatus=" + tripStatus + ", currentMemberCount="
				+ currentMemberCount + ", remainingSpots=" + remainingSpots + ", visibility=" + visibility
				+ ", createdAt=" + createdAt + ", deletedAt=" + deletedAt + ", updatedAt=" + updatedAt + "]";
	}

    
    
}